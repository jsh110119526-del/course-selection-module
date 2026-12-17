package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.CourseLeave;
import com.course.course.domain.bo.CourseLeaveBo;
import com.course.course.domain.vo.CourseLeaveVo;
import com.course.course.mapper.CourseLeaveMapper;
import com.course.course.service.ICourseLeaveService;

import java.util.Collection;
import java.util.List;

/**
 * 学生请假 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class CourseLeaveServiceImpl implements ICourseLeaveService {

    private final CourseLeaveMapper baseMapper;

    @Override
    public PageResult<CourseLeaveVo> selectPageList(CourseLeaveBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CourseLeave> lqw = buildQueryWrapper(bo);
        Page<CourseLeaveVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<CourseLeaveVo> selectList(CourseLeaveBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public CourseLeaveVo selectById(Long leaveId) {
        return baseMapper.selectVoById(leaveId);
    }

    @Override
    public Boolean insertByBo(CourseLeaveBo bo) {
        CourseLeave add = MapstructUtils.convert(bo, CourseLeave.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setLeaveId(add.getLeaveId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CourseLeaveBo bo) {
        CourseLeave update = MapstructUtils.convert(bo, CourseLeave.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<CourseLeave> buildQueryWrapper(CourseLeaveBo bo) {
        LambdaQueryWrapper<CourseLeave> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getStudentId() != null, CourseLeave::getStudentId, bo.getStudentId());
        lqw.like(StringUtils.isNotBlank(bo.getStudentName()), CourseLeave::getStudentName, bo.getStudentName());
        lqw.eq(bo.getCourseId() != null, CourseLeave::getCourseId, bo.getCourseId());
        lqw.like(StringUtils.isNotBlank(bo.getLeaveReason()), CourseLeave::getLeaveReason, bo.getLeaveReason());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), CourseLeave::getStatus, bo.getStatus());
                lqw.orderByDesc(CourseLeave::getLeaveId);
        return lqw;
    }
}
