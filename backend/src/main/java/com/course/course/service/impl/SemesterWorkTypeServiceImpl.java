package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.SemesterWorkType;
import com.course.course.domain.bo.SemesterWorkTypeBo;
import com.course.course.domain.vo.SemesterWorkTypeVo;
import com.course.course.mapper.SemesterWorkTypeMapper;
import com.course.course.service.ISemesterWorkTypeService;

import java.util.Collection;
import java.util.List;

/**
 * 学期工种 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class SemesterWorkTypeServiceImpl implements ISemesterWorkTypeService {

    private final SemesterWorkTypeMapper baseMapper;

    @Override
    public PageResult<SemesterWorkTypeVo> selectPageList(SemesterWorkTypeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SemesterWorkType> lqw = buildQueryWrapper(bo);
        Page<SemesterWorkTypeVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<SemesterWorkTypeVo> selectList(SemesterWorkTypeBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public SemesterWorkTypeVo selectById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public Boolean insertByBo(SemesterWorkTypeBo bo) {
        SemesterWorkType add = MapstructUtils.convert(bo, SemesterWorkType.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(SemesterWorkTypeBo bo) {
        SemesterWorkType update = MapstructUtils.convert(bo, SemesterWorkType.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<SemesterWorkType> buildQueryWrapper(SemesterWorkTypeBo bo) {
        LambdaQueryWrapper<SemesterWorkType> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getSemesterId() != null, SemesterWorkType::getSemesterId, bo.getSemesterId());
        lqw.eq(bo.getWorkTypeId() != null, SemesterWorkType::getWorkTypeId, bo.getWorkTypeId());
                lqw.orderByDesc(SemesterWorkType::getId);
        return lqw;
    }
}
