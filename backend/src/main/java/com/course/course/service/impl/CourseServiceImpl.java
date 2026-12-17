package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.Course;
import com.course.course.domain.bo.CourseBo;
import com.course.course.domain.vo.CourseVo;
import com.course.course.mapper.CourseMapper;
import com.course.course.service.ICourseService;

import java.util.Collection;
import java.util.List;

/**
 * 课程 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class CourseServiceImpl implements ICourseService {

    private final CourseMapper baseMapper;

    @Override
    public PageResult<CourseVo> selectPageList(CourseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Course> lqw = buildQueryWrapper(bo);
        Page<CourseVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<CourseVo> selectList(CourseBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public CourseVo selectById(Long courseId) {
        return baseMapper.selectVoById(courseId);
    }

    @Override
    public Boolean insertByBo(CourseBo bo) {
        Course add = MapstructUtils.convert(bo, Course.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setCourseId(add.getCourseId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CourseBo bo) {
        Course update = MapstructUtils.convert(bo, Course.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<Course> buildQueryWrapper(CourseBo bo) {
        LambdaQueryWrapper<Course> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getSemesterId() != null, Course::getSemesterId, bo.getSemesterId());
        lqw.eq(bo.getCourseTypeId() != null, Course::getCourseTypeId, bo.getCourseTypeId());
        lqw.like(StringUtils.isNotBlank(bo.getCourseCode()), Course::getCourseCode, bo.getCourseCode());
        lqw.like(StringUtils.isNotBlank(bo.getCourseName()), Course::getCourseName, bo.getCourseName());
        lqw.eq(StringUtils.isNotBlank(bo.getCourseNature()), Course::getCourseNature, bo.getCourseNature());
        lqw.eq(StringUtils.isNotBlank(bo.getOpenStatus()), Course::getOpenStatus, bo.getOpenStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getPublishStatus()), Course::getPublishStatus, bo.getPublishStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), Course::getStatus, bo.getStatus());
                lqw.orderByDesc(Course::getCourseId);
        return lqw;
    }
}
