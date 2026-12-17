package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.CourseCoefficient;
import com.course.course.domain.bo.CourseCoefficientBo;
import com.course.course.domain.vo.CourseCoefficientVo;
import com.course.course.mapper.CourseCoefficientMapper;
import com.course.course.service.ICourseCoefficientService;

import java.util.Collection;
import java.util.List;

/**
 * 工种系数 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class CourseCoefficientServiceImpl implements ICourseCoefficientService {

    private final CourseCoefficientMapper baseMapper;

    @Override
    public PageResult<CourseCoefficientVo> selectPageList(CourseCoefficientBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CourseCoefficient> lqw = buildQueryWrapper(bo);
        Page<CourseCoefficientVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<CourseCoefficientVo> selectList(CourseCoefficientBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public CourseCoefficientVo selectById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public Boolean insertByBo(CourseCoefficientBo bo) {
        CourseCoefficient add = MapstructUtils.convert(bo, CourseCoefficient.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CourseCoefficientBo bo) {
        CourseCoefficient update = MapstructUtils.convert(bo, CourseCoefficient.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<CourseCoefficient> buildQueryWrapper(CourseCoefficientBo bo) {
        LambdaQueryWrapper<CourseCoefficient> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getCourseId() != null, CourseCoefficient::getCourseId, bo.getCourseId());
        lqw.eq(bo.getWorkTypeId() != null, CourseCoefficient::getWorkTypeId, bo.getWorkTypeId());
                lqw.orderByDesc(CourseCoefficient::getId);
        return lqw;
    }
}
