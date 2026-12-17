package com.course.course.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import com.course.common.core.exception.ServiceException;
import com.course.common.excel.utils.ExcelBuilder;
import com.course.common.excel.core.ExcelResult;
import com.course.course.domain.*;
import com.course.course.mapper.*;
import com.course.system.api.UserService;
import com.course.system.api.domain.UserDTO;
import org.apache.fesod.sheet.annotation.ExcelProperty;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 课程业务（发布流程 / 批量分配 / 代报名 / 排师排生 / 周期与系数批量）
 * <p>
 * 迁移自老系统 CourseAdminCourseInfo 等控制器的核心动作：
 * 开课→发布→报名窗口；BatchAddPartes 批量分配；SignUp 代报名；SaveDuties 排师。
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class CourseOpsService {

    private final CourseMapper courseMapper;
    private final CourseCycleMapper cycleMapper;
    private final CourseCoefficientMapper coefficientMapper;
    private final CourseGroupRelationMapper groupRelationMapper;
    private final CourseCustomerMapper customerMapper;
    private final CourseDutiesMapper dutiesMapper;
    private final DutiesStudentMapper dutiesStudentMapper;
    private final UserService userService;

    /**
     * 分配导入 Excel 行模型（学号/姓名）。
     */
    public static class CustomerImportRow {
        @ExcelProperty(value = "学号")
        private String studentNo;
        @ExcelProperty(value = "姓名")
        private String studentName;

        public String getStudentNo() { return studentNo; }
        public void setStudentNo(String studentNo) { this.studentNo = studentNo; }
        public String getStudentName() { return studentName; }
        public void setStudentName(String studentName) { this.studentName = studentName; }
    }

    /* ==================== 课程发布流程 ==================== */

    /**
     * 开课（发布前置条件）。
     */
    public void openCourse(Long courseId) {
        updateCourseStatus(courseId, "openStatus", "1", "课程开课失败");
    }

    /**
     * 发布课程（学生端可见，要求已开课）。
     */
    public void publishCourse(Long courseId) {
        Course course = courseMapper.selectById(courseId);
        if (course == null) {
            throw new ServiceException("课程不存在");
        }
        if (!"1".equals(course.getOpenStatus())) {
            throw new ServiceException("请先开课再发布");
        }
        updateCourseStatus(courseId, "publishStatus", "1", "课程发布失败");
    }

    /**
     * 停止发布（学生端不可见）。
     */
    public void stopCourse(Long courseId) {
        updateCourseStatus(courseId, "publishStatus", "0", "课程停止发布失败");
    }

    private void updateCourseStatus(Long courseId, String field, String value, String errMsg) {
        Course update = new Course();
        update.setCourseId(courseId);
        if ("openStatus".equals(field)) {
            update.setOpenStatus(value);
        } else if ("publishStatus".equals(field)) {
            update.setPublishStatus(value);
        }
        int rows = courseMapper.updateById(update);
        if (rows <= 0) {
            throw new ServiceException(errMsg);
        }
    }

    /* ==================== 批量分配学生（分配制核心） ==================== */

    /**
     * Excel 批量分配学生到课程（老系统 BatchAddPartes）。
     * 按学号（sys_user.user_name）匹配用户；已存在则跳过。
     *
     * @return 导入结果描述
     */
    @Transactional(rollbackFor = Exception.class)
    public String importCustomers(MultipartFile file, Long courseId, Long cycleId, Long groupId) {
        Course course = courseMapper.selectById(courseId);
        if (course == null) {
            throw new ServiceException("课程不存在");
        }
        ExcelResult<CustomerImportRow> result;
        try {
            result = ExcelBuilder.read(file.getInputStream(), CustomerImportRow.class).doRead();
        } catch (Exception e) {
            throw new ServiceException("Excel 解析失败：" + e.getMessage());
        }
        List<CustomerImportRow> rows = result.getList();
        if (rows == null || rows.isEmpty()) {
            throw new ServiceException("Excel 中没有数据");
        }
        List<String> studentNos = rows.stream().map(CustomerImportRow::getStudentNo).toList();
        List<UserDTO> users = userService.selectListByUserNames(studentNos);
        Map<String, UserDTO> userMap = users.stream()
            .collect(Collectors.toMap(UserDTO::getUserName, u -> u, (a, b) -> a));
        Set<Long> existingUserIds = customerMapper.selectList(new LambdaQueryWrapper<CourseCustomer>()
                .eq(CourseCustomer::getCourseId, courseId))
            .stream().map(CourseCustomer::getUserId).collect(Collectors.toSet());

        int ok = 0;
        List<String> errors = new ArrayList<>();
        for (CustomerImportRow row : rows) {
            if (row.getStudentNo() == null || row.getStudentNo().isBlank()) {
                continue;
            }
            UserDTO user = userMap.get(row.getStudentNo().trim());
            if (user == null) {
                errors.add(row.getStudentNo() + "：系统中不存在该学号");
                continue;
            }
            if (existingUserIds.contains(user.getUserId())) {
                errors.add(row.getStudentNo() + "：已在名单中，跳过");
                continue;
            }
            CourseCustomer c = new CourseCustomer();
            c.setCourseId(courseId);
            c.setCycleId(cycleId);
            c.setGroupId(groupId);
            c.setUserId(user.getUserId());
            c.setStudentNo(row.getStudentNo().trim());
            c.setStudentName(row.getStudentName() == null ? user.getNickName() : row.getStudentName());
            c.setSource("1");
            c.setStatus("0");
            customerMapper.insert(c);
            existingUserIds.add(user.getUserId());
            ok++;
        }
        return "成功导入 " + ok + " 人" + (errors.isEmpty() ? "" : "；" + errors.size() + " 条未导入（" + String.join("；", errors) + "）");
    }

    /**
     * 管理员代报名（老系统 SignUp/BatchSignUp）。
     */
    @Transactional(rollbackFor = Exception.class)
    public int signUpForStudents(Long courseId, List<Long> userIds) {
        Course course = mustGetCourse(courseId);
        if (!"2".equals(course.getCourseNature())) {
            throw new ServiceException("仅选修（报名制）课程可报名");
        }
        return insertCustomers(courseId, userIds, "3");
    }

    /**
     * 学生自选报名（选修课，含报名窗口与容量校验）。
     */
    @Transactional(rollbackFor = Exception.class)
    public int selfSign(Long courseId, Long userId) {
        Course course = mustGetCourse(courseId);
        LocalDateTime now = LocalDateTime.now();
        if (!"1".equals(course.getPublishStatus())) {
            throw new ServiceException("课程未发布");
        }
        if (course.getSignStartTime() != null && now.isBefore(course.getSignStartTime())) {
            throw new ServiceException("未到报名时间");
        }
        if (course.getSignEndTime() != null && now.isAfter(course.getSignEndTime())) {
            throw new ServiceException("报名时间已结束");
        }
        if (course.getCapacity() != null) {
            Long count = customerMapper.selectCount(new LambdaQueryWrapper<CourseCustomer>()
                .eq(CourseCustomer::getCourseId, courseId));
            if (count >= course.getCapacity()) {
                throw new ServiceException("课程名额已满");
            }
        }
        return insertCustomers(courseId, List.of(userId), "2");
    }

    private int insertCustomers(Long courseId, List<Long> userIds, String source) {
        Set<Long> existing = customerMapper.selectList(new LambdaQueryWrapper<CourseCustomer>()
                .eq(CourseCustomer::getCourseId, courseId))
            .stream().map(CourseCustomer::getUserId).collect(Collectors.toSet());
        int ok = 0;
        List<UserDTO> users = userService.selectListByIds(Set.copyOf(userIds));
        Map<Long, UserDTO> userMap = users.stream().collect(Collectors.toMap(UserDTO::getUserId, u -> u, (a, b) -> a));
        for (Long userId : userIds) {
            if (existing.contains(userId)) {
                continue;
            }
            UserDTO user = userMap.get(userId);
            if (user == null) {
                continue;
            }
            CourseCustomer c = new CourseCustomer();
            c.setCourseId(courseId);
            c.setUserId(userId);
            c.setStudentNo(user.getUserName());
            c.setStudentName(user.getNickName());
            c.setSource(source);
            c.setStatus("0");
            c.setSignTime(LocalDateTime.now());
            customerMapper.insert(c);
            ok++;
        }
        return ok;
    }

    private Course mustGetCourse(Long courseId) {
        Course course = courseMapper.selectById(courseId);
        if (course == null) {
            throw new ServiceException("课程不存在");
        }
        return course;
    }

    /* ==================== 周期 / 系数 / 分组关联 批量保存 ==================== */

    /**
     * 周期整批覆盖保存（老系统 SaveCourseCycleList）。
     */
    @Transactional(rollbackFor = Exception.class)
    public void batchSaveCycles(Long courseId, List<CourseCycle> cycles) {
        cycleMapper.delete(new LambdaQueryWrapper<CourseCycle>().eq(CourseCycle::getCourseId, courseId));
        for (CourseCycle c : cycles) {
            c.setCycleId(null);
            c.setCourseId(courseId);
            cycleMapper.insert(c);
        }
    }

    /**
     * 工种系数整批覆盖保存（老系统 SaveCourseWorkCoefficient）。
     */
    @Transactional(rollbackFor = Exception.class)
    public void batchSaveCoefficients(Long courseId, List<CourseCoefficient> coefficients) {
        coefficientMapper.delete(new LambdaQueryWrapper<CourseCoefficient>()
            .eq(CourseCoefficient::getCourseId, courseId));
        for (CourseCoefficient c : coefficients) {
            c.setId(null);
            c.setCourseId(courseId);
            coefficientMapper.insert(c);
        }
    }

    /**
     * 分组-工种-周期关联整批保存。
     */
    @Transactional(rollbackFor = Exception.class)
    public void batchSaveGroupRelations(Long groupId, List<CourseGroupRelation> relations) {
        groupRelationMapper.delete(new LambdaQueryWrapper<CourseGroupRelation>()
            .eq(CourseGroupRelation::getGroupId, groupId));
        for (CourseGroupRelation r : relations) {
            r.setId(null);
            r.setGroupId(groupId);
            groupRelationMapper.insert(r);
        }
    }

    /* ==================== 排师 / 排生 ==================== */

    /**
     * 按工种指定教师（老系统 SaveDuties）。
     */
    @Transactional(rollbackFor = Exception.class)
    public int saveDuties(Long courseId, Long workTypeId, List<Long> teacherIds, String dutyType) {
        int ok = 0;
        for (Long teacherId : teacherIds) {
            Long exists = dutiesMapper.selectCount(new LambdaQueryWrapper<CourseDuties>()
                .eq(CourseDuties::getCourseId, courseId)
                .eq(CourseDuties::getWorkTypeId, workTypeId)
                .eq(CourseDuties::getTeacherId, teacherId)
                .eq(CourseDuties::getDutyType, dutyType));
            if (exists > 0) {
                continue;
            }
            UserDTO teacher = userService.selectListByIds(Set.of(teacherId)).stream().findFirst().orElse(null);
            CourseDuties d = new CourseDuties();
            d.setCourseId(courseId);
            d.setWorkTypeId(workTypeId);
            d.setTeacherId(teacherId);
            d.setTeacherName(teacher == null ? String.valueOf(teacherId) : teacher.getNickName());
            d.setDutyType(dutyType);
            dutiesMapper.insert(d);
            ok++;
        }
        return ok;
    }

    /**
     * 学生按工种/组落到教师名下（老系统 SaveCourseDutiesStudent）。
     */
    @Transactional(rollbackFor = Exception.class)
    public int assignStudents(Long courseId, Long workTypeId, Long groupId, Long teacherId, List<Long> studentIds) {
        int ok = 0;
        for (Long studentId : studentIds) {
            Long exists = dutiesStudentMapper.selectCount(new LambdaQueryWrapper<DutiesStudent>()
                .eq(DutiesStudent::getCourseId, courseId)
                .eq(DutiesStudent::getWorkTypeId, workTypeId)
                .eq(DutiesStudent::getStudentId, studentId));
            if (exists > 0) {
                DutiesStudent upd = new DutiesStudent();
                upd.setTeacherId(teacherId);
                dutiesStudentMapper.update(upd, new LambdaQueryWrapper<DutiesStudent>()
                    .eq(DutiesStudent::getCourseId, courseId)
                    .eq(DutiesStudent::getWorkTypeId, workTypeId)
                    .eq(DutiesStudent::getStudentId, studentId));
                continue;
            }
            UserDTO student = userService.selectListByIds(Set.of(studentId)).stream().findFirst().orElse(null);
            DutiesStudent ds = new DutiesStudent();
            ds.setCourseId(courseId);
            ds.setWorkTypeId(workTypeId);
            ds.setGroupId(groupId);
            ds.setTeacherId(teacherId);
            ds.setStudentId(studentId);
            ds.setStudentName(student == null ? String.valueOf(studentId) : student.getNickName());
            dutiesStudentMapper.insert(ds);
            ok++;
        }
        return ok;
    }
}
