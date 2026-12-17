package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.CourseType;
import com.course.course.domain.bo.CourseTypeBo;
import com.course.course.domain.vo.CourseTypeVo;
import com.course.course.mapper.CourseTypeMapper;
import com.course.course.service.ICourseTypeService;

import java.util.Collection;
import java.util.List;

/**
 * 课程类型 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class CourseTypeServiceImpl implements ICourseTypeService {

    private final CourseTypeMapper baseMapper;

    @Override
    public PageResult<CourseTypeVo> selectPageList(CourseTypeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CourseType> lqw = buildQueryWrapper(bo);
        Page<CourseTypeVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<CourseTypeVo> selectList(CourseTypeBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public CourseTypeVo selectById(Long courseTypeId) {
        return baseMapper.selectVoById(courseTypeId);
    }

    @Override
    public Boolean insertByBo(CourseTypeBo bo) {
        CourseType add = MapstructUtils.convert(bo, CourseType.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setCourseTypeId(add.getCourseTypeId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CourseTypeBo bo) {
        CourseType update = MapstructUtils.convert(bo, CourseType.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<CourseType> buildQueryWrapper(CourseTypeBo bo) {
        LambdaQueryWrapper<CourseType> lqw = new LambdaQueryWrapper<>();
        lqw.like(StringUtils.isNotBlank(bo.getTypeName()), CourseType::getTypeName, bo.getTypeName());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), CourseType::getStatus, bo.getStatus());
                lqw.orderByDesc(CourseType::getCourseTypeId);
        return lqw;
    }
}
