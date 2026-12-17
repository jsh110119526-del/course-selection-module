package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.CourseCycle;
import com.course.course.domain.bo.CourseCycleBo;
import com.course.course.domain.vo.CourseCycleVo;
import com.course.course.mapper.CourseCycleMapper;
import com.course.course.service.ICourseCycleService;

import java.util.Collection;
import java.util.List;

/**
 * 课程周期 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class CourseCycleServiceImpl implements ICourseCycleService {

    private final CourseCycleMapper baseMapper;

    @Override
    public PageResult<CourseCycleVo> selectPageList(CourseCycleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CourseCycle> lqw = buildQueryWrapper(bo);
        Page<CourseCycleVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<CourseCycleVo> selectList(CourseCycleBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public CourseCycleVo selectById(Long cycleId) {
        return baseMapper.selectVoById(cycleId);
    }

    @Override
    public Boolean insertByBo(CourseCycleBo bo) {
        CourseCycle add = MapstructUtils.convert(bo, CourseCycle.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setCycleId(add.getCycleId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CourseCycleBo bo) {
        CourseCycle update = MapstructUtils.convert(bo, CourseCycle.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<CourseCycle> buildQueryWrapper(CourseCycleBo bo) {
        LambdaQueryWrapper<CourseCycle> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getCourseId() != null, CourseCycle::getCourseId, bo.getCourseId());
                lqw.orderByDesc(CourseCycle::getCycleId);
        return lqw;
    }
}
