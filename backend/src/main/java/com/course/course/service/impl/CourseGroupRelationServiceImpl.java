package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.CourseGroupRelation;
import com.course.course.domain.bo.CourseGroupRelationBo;
import com.course.course.domain.vo.CourseGroupRelationVo;
import com.course.course.mapper.CourseGroupRelationMapper;
import com.course.course.service.ICourseGroupRelationService;

import java.util.Collection;
import java.util.List;

/**
 * 分组关联 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class CourseGroupRelationServiceImpl implements ICourseGroupRelationService {

    private final CourseGroupRelationMapper baseMapper;

    @Override
    public PageResult<CourseGroupRelationVo> selectPageList(CourseGroupRelationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CourseGroupRelation> lqw = buildQueryWrapper(bo);
        Page<CourseGroupRelationVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<CourseGroupRelationVo> selectList(CourseGroupRelationBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public CourseGroupRelationVo selectById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public Boolean insertByBo(CourseGroupRelationBo bo) {
        CourseGroupRelation add = MapstructUtils.convert(bo, CourseGroupRelation.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CourseGroupRelationBo bo) {
        CourseGroupRelation update = MapstructUtils.convert(bo, CourseGroupRelation.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<CourseGroupRelation> buildQueryWrapper(CourseGroupRelationBo bo) {
        LambdaQueryWrapper<CourseGroupRelation> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getGroupId() != null, CourseGroupRelation::getGroupId, bo.getGroupId());
        lqw.eq(bo.getWorkTypeId() != null, CourseGroupRelation::getWorkTypeId, bo.getWorkTypeId());
        lqw.eq(bo.getCycleId() != null, CourseGroupRelation::getCycleId, bo.getCycleId());
                lqw.orderByDesc(CourseGroupRelation::getId);
        return lqw;
    }
}
