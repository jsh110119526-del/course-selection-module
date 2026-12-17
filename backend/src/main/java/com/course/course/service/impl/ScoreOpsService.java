package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import com.course.common.core.exception.ServiceException;
import com.course.common.excel.utils.ExcelBuilder;
import com.course.common.excel.core.ExcelResult;
import com.course.common.satoken.utils.LoginHelper;
import com.course.course.domain.CourseCoefficient;
import com.course.course.domain.CourseCustomer;
import com.course.course.domain.CourseScore;
import com.course.course.domain.DutiesStudent;
import com.course.course.domain.FractionDetail;
import com.course.course.mapper.CourseCoefficientMapper;
import com.course.course.mapper.CourseScoreMapper;
import com.course.course.mapper.DutiesStudentMapper;
import com.course.course.mapper.FractionDetailMapper;
import org.apache.fesod.sheet.annotation.ExcelProperty;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 成绩业务（成绩计算链 / 锁定公布 / 补考 / 导入 / 统计）
 * <p>
 * 迁移自老系统 ResultInput / ResultStatistics / MakeupFraction / ImportFraction：
 * 工种明细分 × 工种系数 加权汇总 → 标准化系数修正 → 最终成绩锁定 → 公布。
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class ScoreOpsService {

    private final FractionDetailMapper detailMapper;
    private final CourseScoreMapper scoreMapper;
    private final CourseCoefficientMapper coefficientMapper;
    private final DutiesStudentMapper dutiesStudentMapper;
    private final com.course.course.mapper.CourseCustomerMapper customerMapper;

    /**
     * 总评导入 Excel 行模型（学号/姓名/总评）。
     */
    public static class FinalImportRow {
        @ExcelProperty(value = "学号")
        private String studentNo;
        @ExcelProperty(value = "姓名")
        private String studentName;
        @ExcelProperty(value = "期末总评")
        private BigDecimal fraction;

        public String getStudentNo() { return studentNo; }
        public void setStudentNo(String studentNo) { this.studentNo = studentNo; }
        public String getStudentName() { return studentName; }
        public void setStudentName(String studentName) { this.studentName = studentName; }
        public BigDecimal getFraction() { return fraction; }
        public void setFraction(BigDecimal fraction) { this.fraction = fraction; }
    }

    /**
     * 教师按工种查询自己名下待录分学生（老系统 GetStudentInfo）。
     * 返回：学生 + 已录明细分（含只读状态）。
     */
    public List<Map<String, Object>> teacherStudents(Long courseId, Long workTypeId) {
        Long teacherId = LoginHelper.getUserId();
        List<DutiesStudent> students = dutiesStudentMapper.selectList(new LambdaQueryWrapper<DutiesStudent>()
            .eq(DutiesStudent::getCourseId, courseId)
            .eq(DutiesStudent::getWorkTypeId, workTypeId)
            .eq(DutiesStudent::getTeacherId, teacherId)
            .orderByAsc(DutiesStudent::getId));
        List<FractionDetail> details = detailMapper.selectList(new LambdaQueryWrapper<FractionDetail>()
            .eq(FractionDetail::getCourseId, courseId)
            .eq(FractionDetail::getWorkTypeId, workTypeId));
        Map<Long, FractionDetail> detailMap = details.stream()
            .collect(Collectors.toMap(FractionDetail::getStudentId, d -> d, (a, b) -> a));
        List<Map<String, Object>> rows = new ArrayList<>();
        for (DutiesStudent s : students) {
            FractionDetail d = detailMap.get(s.getStudentId());
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("studentId", s.getStudentId());
            row.put("studentName", s.getStudentName());
            row.put("detailId", d == null ? null : d.getId());
            row.put("fraction", d == null ? null : d.getFraction());
            row.put("comment", d == null ? null : d.getComment());
            row.put("isReadonly", d != null && "1".equals(d.getIsReadonly()));
            rows.add(row);
        }
        return rows;
    }

    /**
     * 教师批量录入明细分（无则插入，锁定后拒绝）。
     */
    @Transactional(rollbackFor = Exception.class)
    public int saveDetails(Long courseId, Long workTypeId, List<FractionDetail> details) {
        Long teacherId = LoginHelper.getUserId();
        int ok = 0;
        for (FractionDetail d : details) {
            if (d.getStudentId() == null) {
                continue;
            }
            FractionDetail exists = detailMapper.selectOne(new LambdaQueryWrapper<FractionDetail>()
                .eq(FractionDetail::getCourseId, courseId)
                .eq(FractionDetail::getWorkTypeId, workTypeId)
                .eq(FractionDetail::getStudentId, d.getStudentId()));
            if (exists != null) {
                if ("1".equals(exists.getIsReadonly())) {
                    continue;
                }
                FractionDetail upd = new FractionDetail();
                upd.setId(exists.getId());
                upd.setFraction(d.getFraction());
                upd.setComment(d.getComment());
                upd.setTeacherId(teacherId);
                detailMapper.updateById(upd);
            } else {
                FractionDetail ins = new FractionDetail();
                ins.setCourseId(courseId);
                ins.setWorkTypeId(workTypeId);
                ins.setStudentId(d.getStudentId());
                ins.setTeacherId(teacherId);
                ins.setFraction(d.getFraction());
                ins.setComment(d.getComment());
                ins.setIsReadonly("0");
                detailMapper.insert(ins);
            }
            ok++;
        }
        return ok;
    }

    /**
     * 明细分只读锁定/解锁（老系统 UpdateFractionDetailReadOnly 截止防改动）。
     */
    public int lockDetails(Long courseId, boolean readonly) {
        FractionDetail upd = new FractionDetail();
        upd.setIsReadonly(readonly ? "1" : "0");
        return detailMapper.update(upd, new LambdaQueryWrapper<FractionDetail>()
            .eq(FractionDetail::getCourseId, courseId));
    }

    /* ==================== 成绩计算链 ==================== */

    /**
     * 计算汇总分（明细分×工种系数 加权平均；导入/已锁定行跳过）。
     */
    @Transactional(rollbackFor = Exception.class)
    public int calculate(Long courseId) {
        List<CourseScore> lockedScores = scoreMapper.selectList(new LambdaQueryWrapper<CourseScore>()
            .eq(CourseScore::getCourseId, courseId).eq(CourseScore::getLockStatus, "1"));
        if (!lockedScores.isEmpty()) {
            throw new ServiceException("已有锁定成绩，请先删除锁定成绩或解锁后重算");
        }
        List<FractionDetail> details = detailMapper.selectList(new LambdaQueryWrapper<FractionDetail>()
            .eq(FractionDetail::getCourseId, courseId));
        List<CourseCoefficient> coefficients = coefficientMapper.selectList(new LambdaQueryWrapper<CourseCoefficient>()
            .eq(CourseCoefficient::getCourseId, courseId));
        Map<Long, BigDecimal> coefMap = coefficients.stream()
            .collect(Collectors.toMap(CourseCoefficient::getWorkTypeId,
                c -> c.getCoefficient() == null ? BigDecimal.ONE : c.getCoefficient(), (a, b) -> a));
        // 学生 → (工种 → 分数)
        Map<Long, Map<Long, BigDecimal>> byStudent = new HashMap<>();
        Map<Long, String> names = new HashMap<>();
        for (FractionDetail d : details) {
            if (d.getFraction() == null) {
                continue;
            }
            byStudent.computeIfAbsent(d.getStudentId(), k -> new HashMap<>())
                .put(d.getWorkTypeId(), d.getFraction());
        }
        List<CourseScore> imported = scoreMapper.selectList(new LambdaQueryWrapper<CourseScore>()
            .eq(CourseScore::getCourseId, courseId).eq(CourseScore::getImportFlag, "1"));
        for (CourseScore s : imported) {
            names.put(s.getStudentId(), s.getStudentName());
        }
        // 已有成绩行保留 standard 系数与导入标记
        Map<Long, CourseScore> existing = scoreMapper.selectList(new LambdaQueryWrapper<CourseScore>()
                .eq(CourseScore::getCourseId, courseId))
            .stream().collect(Collectors.toMap(CourseScore::getStudentId, s -> s, (a, b) -> a));

        int count = 0;
        for (Map.Entry<Long, Map<Long, BigDecimal>> e : byStudent.entrySet()) {
            Long studentId = e.getKey();
            CourseScore exists = existing.get(studentId);
            if (exists != null && "1".equals(exists.getImportFlag())) {
                continue; // 导入总评不重算
            }
            BigDecimal sum = BigDecimal.ZERO;
            BigDecimal weight = BigDecimal.ZERO;
            for (Map.Entry<Long, BigDecimal> d : e.getValue().entrySet()) {
                BigDecimal coef = coefMap.getOrDefault(d.getKey(), BigDecimal.ONE);
                sum = sum.add(d.getValue().multiply(coef));
                weight = weight.add(coef);
            }
            BigDecimal total = weight.compareTo(BigDecimal.ZERO) > 0
                ? sum.divide(weight, 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
            if (exists != null) {
                CourseScore upd = new CourseScore();
                upd.setId(exists.getId());
                upd.setTotalFraction(total);
                BigDecimal std = exists.getStandardCoefficient();
                upd.setFinalFraction(std == null ? total
                    : total.multiply(std).setScale(2, RoundingMode.HALF_UP));
                upd.setCalcTime(LocalDateTime.now());
                scoreMapper.updateById(upd);
            } else {
                CourseScore ins = new CourseScore();
                ins.setCourseId(courseId);
                ins.setStudentId(studentId);
                ins.setStudentName(names.get(studentId));
                ins.setTotalFraction(total);
                ins.setFinalFraction(total);
                ins.setIsDelayed("0");
                ins.setImportFlag("0");
                ins.setLockStatus("0");
                ins.setPublishStatus("0");
                ins.setCalcTime(LocalDateTime.now());
                scoreMapper.insert(ins);
            }
            count++;
        }
        return count;
    }

    /**
     * 标准化系数修正（课程级，作用于全部未锁定行：最终 = 汇总 × 系数）。
     */
    @Transactional(rollbackFor = Exception.class)
    public int applyStandardCoefficient(Long courseId, BigDecimal coefficient) {
        List<CourseScore> scores = scoreMapper.selectList(new LambdaQueryWrapper<CourseScore>()
            .eq(CourseScore::getCourseId, courseId));
        int ok = 0;
        for (CourseScore s : scores) {
            if ("1".equals(s.getLockStatus()) || "1".equals(s.getImportFlag())) {
                continue;
            }
            CourseScore upd = new CourseScore();
            upd.setId(s.getId());
            upd.setStandardCoefficient(coefficient);
            BigDecimal total = s.getTotalFraction() == null ? BigDecimal.ZERO : s.getTotalFraction();
            upd.setFinalFraction(coefficient == null ? total
                : total.multiply(coefficient).setScale(2, RoundingMode.HALF_UP));
            scoreMapper.updateById(upd);
            ok++;
        }
        return ok;
    }

    /**
     * 修订单人最终成绩（锁定前人工调整，老系统 SaveUpdateFraction）。
     */
    public void reviseFinal(Long scoreId, BigDecimal finalFraction) {
        CourseScore s = mustGetScore(scoreId);
        if ("1".equals(s.getLockStatus())) {
            throw new ServiceException("成绩已锁定，不能修订");
        }
        CourseScore upd = new CourseScore();
        upd.setId(scoreId);
        upd.setFinalFraction(finalFraction);
        scoreMapper.updateById(upd);
    }

    /**
     * 锁定课程全部成绩（老系统 SaveUpdateFinalFraction）。
     */
    @Transactional(rollbackFor = Exception.class)
    public int lockCourse(Long courseId) {
        CourseScore upd = new CourseScore();
        upd.setLockStatus("1");
        return scoreMapper.update(upd, new LambdaQueryWrapper<CourseScore>()
            .eq(CourseScore::getCourseId, courseId)
            .ne(CourseScore::getLockStatus, "1"));
    }

    /**
     * 解锁（修订通道，管理端使用）。
     */
    public int unlockCourse(Long courseId) {
        CourseScore upd = new CourseScore();
        upd.setLockStatus("0");
        return scoreMapper.update(upd, new LambdaQueryWrapper<CourseScore>()
            .eq(CourseScore::getCourseId, courseId));
    }

    /**
     * 公布成绩（学生端可见，老系统 IsPublishedResults）。
     */
    public int publishCourseScore(Long courseId) {
        Long unLocked = scoreMapper.selectCount(new LambdaQueryWrapper<CourseScore>()
            .eq(CourseScore::getCourseId, courseId).ne(CourseScore::getLockStatus, "1"));
        if (unLocked > 0) {
            throw new ServiceException("尚有 " + unLocked + " 条成绩未锁定，公布前请先锁定");
        }
        CourseScore upd = new CourseScore();
        upd.setPublishStatus("1");
        return scoreMapper.update(upd, new LambdaQueryWrapper<CourseScore>()
            .eq(CourseScore::getCourseId, courseId).eq(CourseScore::getPublishStatus, "0"));
    }

    /**
     * 删除课程成绩（重算通道，锁定后拒绝，老系统 DeleteCourseScore）。
     */
    @Transactional(rollbackFor = Exception.class)
    public int deleteByCourse(Long courseId) {
        Long locked = scoreMapper.selectCount(new LambdaQueryWrapper<CourseScore>()
            .eq(CourseScore::getCourseId, courseId).eq(CourseScore::getLockStatus, "1"));
        if (locked > 0) {
            throw new ServiceException("存在已锁定成绩，不能删除");
        }
        return scoreMapper.delete(new LambdaQueryWrapper<CourseScore>()
            .eq(CourseScore::getCourseId, courseId));
    }

    /**
     * 补考成绩录入（按总评行，老系统 MakeupFraction）。
     */
    public void makeup(Long scoreId, BigDecimal makeupFraction) {
        CourseScore s = mustGetScore(scoreId);
        CourseScore upd = new CourseScore();
        upd.setId(scoreId);
        upd.setMakeupFraction(makeupFraction);
        scoreMapper.updateById(upd);
    }

    /**
     * 缓交标记。
     */
    public void markDelayed(Long scoreId, boolean delayed) {
        CourseScore upd = new CourseScore();
        upd.setId(scoreId);
        upd.setIsDelayed(delayed ? "1" : "0");
        scoreMapper.updateById(upd);
    }

    /**
     * 期末总评 Excel 批量导入（旁路通道，老系统 ImportFinalFraction）。
     */
    @Transactional(rollbackFor = Exception.class)
    public String importFinal(MultipartFile file, Long courseId) {
        ExcelResult<FinalImportRow> result;
        try {
            result = ExcelBuilder.read(file.getInputStream(), FinalImportRow.class).doRead();
        } catch (Exception e) {
            throw new ServiceException("Excel 解析失败：" + e.getMessage());
        }
        List<FinalImportRow> rows = result.getList();
        if (rows == null || rows.isEmpty()) {
            throw new ServiceException("Excel 中没有数据");
        }
        int ok = 0;
        List<String> errors = new ArrayList<>();
        Map<String, CourseScore> byStudentNo = new HashMap<>();
        // 通过名单把学号映射为总评行
        for (CourseImportContext ctx : loadCourseScoreContext(courseId)) {
            byStudentNo.put(ctx.studentNo(), ctx.score());
        }
        for (FinalImportRow row : rows) {
            if (row.getStudentNo() == null || row.getStudentNo().isBlank()) {
                continue;
            }
            CourseScore exists = byStudentNo.get(row.getStudentNo().trim());
            if (exists == null) {
                errors.add(row.getStudentNo() + "：不在课程名单或无成绩行");
                continue;
            }
            CourseScore upd = new CourseScore();
            upd.setId(exists.getId());
            upd.setImportFlag("1");
            upd.setTotalFraction(row.getFraction());
            upd.setFinalFraction(row.getFraction());
            upd.setCalcTime(LocalDateTime.now());
            scoreMapper.updateById(upd);
            ok++;
        }
        return "成功导入 " + ok + " 条" + (errors.isEmpty() ? "" : "；" + errors.size() + " 条失败（" + String.join("；", errors) + "）");
    }

    private record CourseImportContext(String studentNo, CourseScore score) { }

    private List<CourseImportContext> loadCourseScoreContext(Long courseId) {
        // 学号在 xk_course_customer 上，逐行关联总评
        List<CourseScore> scores = scoreMapper.selectList(new LambdaQueryWrapper<CourseScore>()
            .eq(CourseScore::getCourseId, courseId));
        Map<Long, CourseScore> byStudent = scores.stream()
            .collect(Collectors.toMap(CourseScore::getStudentId, s -> s, (a, b) -> a));
        List<CourseCustomer> customers =
            customerMapper == null ? List.of() : customerMapper.selectList(
                new LambdaQueryWrapper<com.course.course.domain.CourseCustomer>()
                    .eq(CourseCustomer::getCourseId, courseId));
        List<CourseImportContext> ctx = new ArrayList<>();
        for (CourseCustomer c : customers) {
            CourseScore s = byStudent.get(c.getUserId());
            if (s != null) {
                ctx.add(new CourseImportContext(c.getStudentNo(), s));
            }
        }
        return ctx;
    }

    private CourseScore mustGetScore(Long scoreId) {
        CourseScore s = scoreMapper.selectById(scoreId);
        if (s == null) {
            throw new ServiceException("成绩记录不存在");
        }
        return s;
    }

    /* ==================== 统计 ==================== */

    /**
     * 课程维度统计：最终成绩 均分/最高/最低/人数，以及各工种明细分均分。
     */
    public Map<String, Object> courseStat(Long courseId) {
        Map<String, Object> stat = new LinkedHashMap<>();
        List<CourseScore> scores = scoreMapper.selectList(new LambdaQueryWrapper<CourseScore>()
            .eq(CourseScore::getCourseId, courseId).eq(CourseScore::getPublishStatus, "1"));
        DoubleSummaryStatistics summary = scores.stream()
            .filter(s -> s.getFinalFraction() != null)
            .mapToDouble(s -> s.getFinalFraction().doubleValue()).summaryStatistics();
        stat.put("count", summary.getCount());
        stat.put("avg", round2(summary.getAverage()));
        stat.put("max", round2(summary.getMax()));
        stat.put("min", round2(summary.getMin()));
        // 各工种均分（明细）
        List<Map<String, Object>> workRows = detailMapper.selectMaps(new QueryWrapper<FractionDetail>()
            .select("work_type_id AS workTypeId", "AVG(fraction) AS avgFraction", "COUNT(*) AS cnt")
            .eq("course_id", courseId).groupBy("work_type_id"));
        stat.put("workTypes", workRows);
        return stat;
    }

    /**
     * 教师维度统计：各教师所录明细分均分。
     */
    public List<Map<String, Object>> teacherStat(Long courseId) {
        return detailMapper.selectMaps(new QueryWrapper<FractionDetail>()
            .select("teacher_id AS teacherId", "COUNT(*) AS cnt", "AVG(fraction) AS avgFraction")
            .eq(courseId != null, "course_id", courseId)
            .isNotNull("teacher_id")
            .groupBy("teacher_id"));
    }

    private Double round2(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}
