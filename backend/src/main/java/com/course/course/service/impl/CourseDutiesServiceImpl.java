package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.CourseDuties;
import com.course.course.domain.bo.CourseDutiesBo;
import com.course.course.domain.vo.CourseDutiesVo;
import com.course.course.mapper.CourseDutiesMapper;
import com.course.course.service.ICourseDutiesService;

import java.util.Collection;
import java.util.List;

/**
 * 教师安排 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class CourseDutiesServiceImpl implements ICourseDutiesService {

    private final CourseDutiesMapper baseMapper;

    @Override
    public PageResult<CourseDutiesVo> selectPageList(CourseDutiesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CourseDuties> lqw = buildQueryWrapper(bo);
        Page<CourseDutiesVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<CourseDutiesVo> selectList(CourseDutiesBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public CourseDutiesVo selectById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public Boolean insertByBo(CourseDutiesBo bo) {
        CourseDuties add = MapstructUtils.convert(bo, CourseDuties.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CourseDutiesBo bo) {
        CourseDuties update = MapstructUtils.convert(bo, CourseDuties.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<CourseDuties> buildQueryWrapper(CourseDutiesBo bo) {
        LambdaQueryWrapper<CourseDuties> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getCourseId() != null, CourseDuties::getCourseId, bo.getCourseId());
        lqw.eq(bo.getWorkTypeId() != null, CourseDuties::getWorkTypeId, bo.getWorkTypeId());
        lqw.eq(bo.getTeacherId() != null, CourseDuties::getTeacherId, bo.getTeacherId());
        lqw.like(StringUtils.isNotBlank(bo.getTeacherName()), CourseDuties::getTeacherName, bo.getTeacherName());
        lqw.eq(StringUtils.isNotBlank(bo.getDutyType()), CourseDuties::getDutyType, bo.getDutyType());
                lqw.orderByDesc(CourseDuties::getId);
        return lqw;
    }
}
