package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.Holiday;
import com.course.course.domain.bo.HolidayBo;
import com.course.course.domain.vo.HolidayVo;
import com.course.course.mapper.HolidayMapper;
import com.course.course.service.IHolidayService;

import java.util.Collection;
import java.util.List;

/**
 * 学期假期 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class HolidayServiceImpl implements IHolidayService {

    private final HolidayMapper baseMapper;

    @Override
    public PageResult<HolidayVo> selectPageList(HolidayBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Holiday> lqw = buildQueryWrapper(bo);
        Page<HolidayVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<HolidayVo> selectList(HolidayBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public HolidayVo selectById(Long holidayId) {
        return baseMapper.selectVoById(holidayId);
    }

    @Override
    public Boolean insertByBo(HolidayBo bo) {
        Holiday add = MapstructUtils.convert(bo, Holiday.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setHolidayId(add.getHolidayId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(HolidayBo bo) {
        Holiday update = MapstructUtils.convert(bo, Holiday.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<Holiday> buildQueryWrapper(HolidayBo bo) {
        LambdaQueryWrapper<Holiday> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getSemesterId() != null, Holiday::getSemesterId, bo.getSemesterId());
        lqw.like(StringUtils.isNotBlank(bo.getHolidayName()), Holiday::getHolidayName, bo.getHolidayName());
                lqw.orderByDesc(Holiday::getHolidayId);
        return lqw;
    }
}
