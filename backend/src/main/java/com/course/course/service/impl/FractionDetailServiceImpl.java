package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.FractionDetail;
import com.course.course.domain.bo.FractionDetailBo;
import com.course.course.domain.vo.FractionDetailVo;
import com.course.course.mapper.FractionDetailMapper;
import com.course.course.service.IFractionDetailService;

import java.util.Collection;
import java.util.List;

/**
 * 工种明细分 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class FractionDetailServiceImpl implements IFractionDetailService {

    private final FractionDetailMapper baseMapper;

    @Override
    public PageResult<FractionDetailVo> selectPageList(FractionDetailBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<FractionDetail> lqw = buildQueryWrapper(bo);
        Page<FractionDetailVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<FractionDetailVo> selectList(FractionDetailBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public FractionDetailVo selectById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public Boolean insertByBo(FractionDetailBo bo) {
        FractionDetail add = MapstructUtils.convert(bo, FractionDetail.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(FractionDetailBo bo) {
        FractionDetail update = MapstructUtils.convert(bo, FractionDetail.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<FractionDetail> buildQueryWrapper(FractionDetailBo bo) {
        LambdaQueryWrapper<FractionDetail> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getCourseId() != null, FractionDetail::getCourseId, bo.getCourseId());
        lqw.eq(bo.getWorkTypeId() != null, FractionDetail::getWorkTypeId, bo.getWorkTypeId());
        lqw.eq(bo.getStudentId() != null, FractionDetail::getStudentId, bo.getStudentId());
        lqw.eq(bo.getTeacherId() != null, FractionDetail::getTeacherId, bo.getTeacherId());
        lqw.eq(StringUtils.isNotBlank(bo.getIsReadonly()), FractionDetail::getIsReadonly, bo.getIsReadonly());
                lqw.orderByDesc(FractionDetail::getId);
        return lqw;
    }
}
