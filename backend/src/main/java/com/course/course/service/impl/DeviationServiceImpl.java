package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.Deviation;
import com.course.course.domain.bo.DeviationBo;
import com.course.course.domain.vo.DeviationVo;
import com.course.course.mapper.DeviationMapper;
import com.course.course.service.IDeviationService;

import java.util.Collection;
import java.util.List;

/**
 * 偏差记录 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class DeviationServiceImpl implements IDeviationService {

    private final DeviationMapper baseMapper;

    @Override
    public PageResult<DeviationVo> selectPageList(DeviationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Deviation> lqw = buildQueryWrapper(bo);
        Page<DeviationVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<DeviationVo> selectList(DeviationBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public DeviationVo selectById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public Boolean insertByBo(DeviationBo bo) {
        Deviation add = MapstructUtils.convert(bo, Deviation.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(DeviationBo bo) {
        Deviation update = MapstructUtils.convert(bo, Deviation.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<Deviation> buildQueryWrapper(DeviationBo bo) {
        LambdaQueryWrapper<Deviation> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getStudentId() != null, Deviation::getStudentId, bo.getStudentId());
        lqw.like(StringUtils.isNotBlank(bo.getStudentName()), Deviation::getStudentName, bo.getStudentName());
        lqw.eq(bo.getCourseId() != null, Deviation::getCourseId, bo.getCourseId());
        lqw.eq(bo.getWorkTypeId() != null, Deviation::getWorkTypeId, bo.getWorkTypeId());
        lqw.eq(bo.getTeacherId() != null, Deviation::getTeacherId, bo.getTeacherId());
        lqw.eq(StringUtils.isNotBlank(bo.getDeviationType()), Deviation::getDeviationType, bo.getDeviationType());
        lqw.like(StringUtils.isNotBlank(bo.getDeviationContent()), Deviation::getDeviationContent, bo.getDeviationContent());
                lqw.orderByDesc(Deviation::getId);
        return lqw;
    }
}
