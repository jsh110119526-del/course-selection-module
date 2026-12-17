package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.WorkType;
import com.course.course.domain.bo.WorkTypeBo;
import com.course.course.domain.vo.WorkTypeVo;
import com.course.course.mapper.WorkTypeMapper;
import com.course.course.service.IWorkTypeService;

import java.util.Collection;
import java.util.List;

/**
 * 工种 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class WorkTypeServiceImpl implements IWorkTypeService {

    private final WorkTypeMapper baseMapper;

    @Override
    public PageResult<WorkTypeVo> selectPageList(WorkTypeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<WorkType> lqw = buildQueryWrapper(bo);
        Page<WorkTypeVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<WorkTypeVo> selectList(WorkTypeBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public WorkTypeVo selectById(Long workTypeId) {
        return baseMapper.selectVoById(workTypeId);
    }

    @Override
    public Boolean insertByBo(WorkTypeBo bo) {
        WorkType add = MapstructUtils.convert(bo, WorkType.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setWorkTypeId(add.getWorkTypeId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(WorkTypeBo bo) {
        WorkType update = MapstructUtils.convert(bo, WorkType.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<WorkType> buildQueryWrapper(WorkTypeBo bo) {
        LambdaQueryWrapper<WorkType> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getParentId() != null, WorkType::getParentId, bo.getParentId());
        lqw.like(StringUtils.isNotBlank(bo.getWorkName()), WorkType::getWorkName, bo.getWorkName());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), WorkType::getStatus, bo.getStatus());
                lqw.orderByAsc(WorkType::getSortOrder);
        return lqw;
    }
}
