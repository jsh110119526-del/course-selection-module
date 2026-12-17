package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.DutiesStudent;
import com.course.course.domain.bo.DutiesStudentBo;
import com.course.course.domain.vo.DutiesStudentVo;
import com.course.course.mapper.DutiesStudentMapper;
import com.course.course.service.IDutiesStudentService;

import java.util.Collection;
import java.util.List;

/**
 * 学生安排 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class DutiesStudentServiceImpl implements IDutiesStudentService {

    private final DutiesStudentMapper baseMapper;

    @Override
    public PageResult<DutiesStudentVo> selectPageList(DutiesStudentBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DutiesStudent> lqw = buildQueryWrapper(bo);
        Page<DutiesStudentVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<DutiesStudentVo> selectList(DutiesStudentBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public DutiesStudentVo selectById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public Boolean insertByBo(DutiesStudentBo bo) {
        DutiesStudent add = MapstructUtils.convert(bo, DutiesStudent.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(DutiesStudentBo bo) {
        DutiesStudent update = MapstructUtils.convert(bo, DutiesStudent.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<DutiesStudent> buildQueryWrapper(DutiesStudentBo bo) {
        LambdaQueryWrapper<DutiesStudent> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getCourseId() != null, DutiesStudent::getCourseId, bo.getCourseId());
        lqw.eq(bo.getWorkTypeId() != null, DutiesStudent::getWorkTypeId, bo.getWorkTypeId());
        lqw.eq(bo.getGroupId() != null, DutiesStudent::getGroupId, bo.getGroupId());
        lqw.eq(bo.getTeacherId() != null, DutiesStudent::getTeacherId, bo.getTeacherId());
        lqw.eq(bo.getStudentId() != null, DutiesStudent::getStudentId, bo.getStudentId());
        lqw.like(StringUtils.isNotBlank(bo.getStudentName()), DutiesStudent::getStudentName, bo.getStudentName());
                lqw.orderByDesc(DutiesStudent::getId);
        return lqw;
    }
}
