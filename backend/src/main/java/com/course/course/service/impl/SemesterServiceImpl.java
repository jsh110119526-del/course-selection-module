package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.Semester;
import com.course.course.domain.bo.SemesterBo;
import com.course.course.domain.vo.SemesterVo;
import com.course.course.mapper.SemesterMapper;
import com.course.course.service.ISemesterService;

import java.util.Collection;
import java.util.List;

/**
 * 学期 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class SemesterServiceImpl implements ISemesterService {

    private final SemesterMapper baseMapper;

    @Override
    public PageResult<SemesterVo> selectPageList(SemesterBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Semester> lqw = buildQueryWrapper(bo);
        Page<SemesterVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<SemesterVo> selectList(SemesterBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public SemesterVo selectById(Long semesterId) {
        return baseMapper.selectVoById(semesterId);
    }

    @Override
    public Boolean insertByBo(SemesterBo bo) {
        Semester add = MapstructUtils.convert(bo, Semester.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setSemesterId(add.getSemesterId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(SemesterBo bo) {
        Semester update = MapstructUtils.convert(bo, Semester.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<Semester> buildQueryWrapper(SemesterBo bo) {
        LambdaQueryWrapper<Semester> lqw = new LambdaQueryWrapper<>();
        lqw.like(StringUtils.isNotBlank(bo.getSemesterName()), Semester::getSemesterName, bo.getSemesterName());
        lqw.eq(StringUtils.isNotBlank(bo.getIsDefault()), Semester::getIsDefault, bo.getIsDefault());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), Semester::getStatus, bo.getStatus());
                lqw.orderByDesc(Semester::getSemesterId);
        return lqw;
    }
}
