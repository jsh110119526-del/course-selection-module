package com.course.course.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.course.common.core.exception.ServiceException;
import com.course.common.core.utils.MapstructUtils;
import com.course.course.domain.CourseWorkHour;
import com.course.course.domain.Semester;
import com.course.course.domain.SemesterWorkType;
import com.course.course.domain.WorkType;
import com.course.course.domain.bo.SemesterBo;
import com.course.course.domain.bo.WorkTypeBo;
import com.course.course.domain.vo.SemesterVo;
import com.course.course.domain.vo.WorkTypeVo;
import com.course.course.mapper.CourseWorkHourMapper;
import com.course.course.mapper.SemesterMapper;
import com.course.course.mapper.SemesterWorkTypeMapper;
import com.course.course.mapper.WorkTypeMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 基础设置业务（学期/工种树/学期工种/类型工时）
 * <p>
 * 迁移自老系统：学期默认唯一、新学期复制配置、工种树推送学期、按类型配工时。
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class BaseSetupService {

    private final SemesterMapper semesterMapper;
    private final WorkTypeMapper workTypeMapper;
    private final SemesterWorkTypeMapper semesterWorkTypeMapper;
    private final CourseWorkHourMapper workHourMapper;

    /**
     * 设为默认学期（全局唯一：先清后设）。
     */
    @Transactional(rollbackFor = Exception.class)
    public void setDefault(Long semesterId) {
        Semester semester = semesterMapper.selectById(semesterId);
        if (semester == null) {
            throw new ServiceException("学期不存在");
        }
        Semester reset = new Semester();
        reset.setIsDefault("0");
        semesterMapper.update(reset, new LambdaQueryWrapper<Semester>().eq(Semester::getIsDefault, "1"));
        Semester set = new Semester();
        set.setSemesterId(semesterId);
        set.setIsDefault("1");
        semesterMapper.updateById(set);
    }

    /**
     * 复制上学期的工种与工时配置到目标学期（老系统 CopySemesterWorkType）。
     */
    @Transactional(rollbackFor = Exception.class)
    public int copyConfig(Long fromSemesterId, Long toSemesterId) {
        List<SemesterWorkType> sources = semesterWorkTypeMapper.selectList(
            new LambdaQueryWrapper<SemesterWorkType>().eq(SemesterWorkType::getSemesterId, fromSemesterId));
        int copied = 0;
        for (SemesterWorkType s : sources) {
            Long exists = semesterWorkTypeMapper.selectCount(new LambdaQueryWrapper<SemesterWorkType>()
                .eq(SemesterWorkType::getSemesterId, toSemesterId)
                .eq(SemesterWorkType::getWorkTypeId, s.getWorkTypeId()));
            if (exists == 0) {
                SemesterWorkType t = new SemesterWorkType();
                t.setSemesterId(toSemesterId);
                t.setWorkTypeId(s.getWorkTypeId());
                semesterWorkTypeMapper.insert(t);
                copied++;
            }
        }
        List<CourseWorkHour> hours = workHourMapper.selectList(
            new LambdaQueryWrapper<CourseWorkHour>().eq(CourseWorkHour::getSemesterId, fromSemesterId));
        for (CourseWorkHour h : hours) {
            Long exists = workHourMapper.selectCount(new LambdaQueryWrapper<CourseWorkHour>()
                .eq(CourseWorkHour::getSemesterId, toSemesterId)
                .eq(CourseWorkHour::getCourseTypeId, h.getCourseTypeId())
                .eq(CourseWorkHour::getWorkTypeId, h.getWorkTypeId()));
            if (exists == 0) {
                CourseWorkHour nh = new CourseWorkHour();
                nh.setSemesterId(toSemesterId);
                nh.setCourseTypeId(h.getCourseTypeId());
                nh.setWorkTypeId(h.getWorkTypeId());
                nh.setWorkHours(h.getWorkHours());
                workHourMapper.insert(nh);
            }
        }
        return copied;
    }

    /**
     * 工种树（含子节点递归结构，迁移自老系统 TreeClassification）。
     */
    public List<WorkTypeVo> workTypeTree(WorkTypeBo bo) {
        List<WorkType> all = workTypeMapper.selectList(new LambdaQueryWrapper<WorkType>()
            .eq(bo.getStatus() != null && !bo.getStatus().isEmpty(), WorkType::getStatus, bo.getStatus())
            .like(bo.getWorkName() != null && !bo.getWorkName().isEmpty(), WorkType::getWorkName, bo.getWorkName())
            .orderByAsc(WorkType::getSortOrder));
        List<WorkTypeVo> vos = BeanUtil.copyToList(all, WorkTypeVo.class);
        Map<Long, List<WorkTypeVo>> childrenMap = vos.stream()
            .collect(Collectors.groupingBy(v -> v.getParentId() == null ? 0L : v.getParentId()));
        List<WorkTypeVo> roots = new ArrayList<>();
        for (WorkTypeVo vo : vos) {
            vo.setChildren(childrenMap.get(vo.getWorkTypeId()));
            if (vo.getParentId() == null || vo.getParentId() == 0L) {
                roots.add(vo);
            }
        }
        return roots;
    }

    /**
     * 工种推送到学期（老系统 SaveSemesterWorkType）。
     */
    @Transactional(rollbackFor = Exception.class)
    public int pushToSemester(Long semesterId, List<Long> workTypeIds) {
        int added = 0;
        for (Long workTypeId : workTypeIds) {
            Long exists = semesterWorkTypeMapper.selectCount(new LambdaQueryWrapper<SemesterWorkType>()
                .eq(SemesterWorkType::getSemesterId, semesterId)
                .eq(SemesterWorkType::getWorkTypeId, workTypeId));
            if (exists == 0) {
                SemesterWorkType t = new SemesterWorkType();
                t.setSemesterId(semesterId);
                t.setWorkTypeId(workTypeId);
                semesterWorkTypeMapper.insert(t);
                added++;
            }
        }
        return added;
    }

    /**
     * 学期工时矩阵查询：返回 学期工种 × 该类型工时。
     */
    public Map<String, Object> workHourMatrix(Long semesterId, Long courseTypeId) {
        List<SemesterWorkType> semWorks = semesterWorkTypeMapper.selectList(
            new LambdaQueryWrapper<SemesterWorkType>().eq(SemesterWorkType::getSemesterId, semesterId));
        List<Long> workTypeIds = semWorks.stream().map(SemesterWorkType::getWorkTypeId).toList();
        List<WorkType> workTypes = workTypeIds.isEmpty() ? List.of()
            : workTypeMapper.selectBatchIds(workTypeIds);
        List<CourseWorkHour> hours = workHourMapper.selectList(new LambdaQueryWrapper<CourseWorkHour>()
            .eq(CourseWorkHour::getSemesterId, semesterId)
            .eq(CourseWorkHour::getCourseTypeId, courseTypeId));
        Map<Long, CourseWorkHour> hourMap = hours.stream()
            .collect(Collectors.toMap(CourseWorkHour::getWorkTypeId, h -> h));
        List<Map<String, Object>> rows = workTypes.stream().map(w -> {
            CourseWorkHour h = hourMap.get(w.getWorkTypeId());
            Map<String, Object> row = new java.util.LinkedHashMap<>();
            row.put("workTypeId", w.getWorkTypeId());
            row.put("workName", w.getWorkName());
            row.put("workHours", h == null ? null : h.getWorkHours());
            return row;
        }).collect(Collectors.toList());
        return Map.of("rows", rows);
    }

    /**
     * 工时批量保存（按学期+类型整批覆盖）。
     */
    @Transactional(rollbackFor = Exception.class)
    public void batchSaveWorkHours(Long semesterId, Long courseTypeId, List<CourseWorkHour> hours) {
        workHourMapper.delete(new LambdaQueryWrapper<CourseWorkHour>()
            .eq(CourseWorkHour::getSemesterId, semesterId)
            .eq(CourseWorkHour::getCourseTypeId, courseTypeId));
        for (CourseWorkHour h : hours) {
            h.setId(null);
            h.setSemesterId(semesterId);
            h.setCourseTypeId(courseTypeId);
            workHourMapper.insert(h);
        }
    }

    /**
     * 当前默认学期。
     */
    public SemesterVo defaultSemester() {
        Semester semester = semesterMapper.selectOne(
            new LambdaQueryWrapper<Semester>().eq(Semester::getIsDefault, "1").last("limit 1"));
        return semester == null ? null : MapstructUtils.convert(semester, SemesterVo.class);
    }
}
