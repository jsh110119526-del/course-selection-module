package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.CourseWorkHour;
import com.course.course.domain.bo.CourseWorkHourBo;
import com.course.course.domain.vo.CourseWorkHourVo;
import com.course.course.mapper.CourseWorkHourMapper;
import com.course.course.service.ICourseWorkHourService;

import java.util.Collection;
import java.util.List;

/**
 * 类型工时 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class CourseWorkHourServiceImpl implements ICourseWorkHourService {

    private final CourseWorkHourMapper baseMapper;

    @Override
    public PageResult<CourseWorkHourVo> selectPageList(CourseWorkHourBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CourseWorkHour> lqw = buildQueryWrapper(bo);
        Page<CourseWorkHourVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<CourseWorkHourVo> selectList(CourseWorkHourBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public CourseWorkHourVo selectById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public Boolean insertByBo(CourseWorkHourBo bo) {
        CourseWorkHour add = MapstructUtils.convert(bo, CourseWorkHour.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CourseWorkHourBo bo) {
        CourseWorkHour update = MapstructUtils.convert(bo, CourseWorkHour.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<CourseWorkHour> buildQueryWrapper(CourseWorkHourBo bo) {
        LambdaQueryWrapper<CourseWorkHour> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getSemesterId() != null, CourseWorkHour::getSemesterId, bo.getSemesterId());
        lqw.eq(bo.getCourseTypeId() != null, CourseWorkHour::getCourseTypeId, bo.getCourseTypeId());
        lqw.eq(bo.getWorkTypeId() != null, CourseWorkHour::getWorkTypeId, bo.getWorkTypeId());
                lqw.orderByDesc(CourseWorkHour::getId);
        return lqw;
    }
}
