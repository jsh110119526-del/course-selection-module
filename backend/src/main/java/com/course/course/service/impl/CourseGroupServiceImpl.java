package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.CourseGroup;
import com.course.course.domain.bo.CourseGroupBo;
import com.course.course.domain.vo.CourseGroupVo;
import com.course.course.mapper.CourseGroupMapper;
import com.course.course.service.ICourseGroupService;

import java.util.Collection;
import java.util.List;

/**
 * 课程分组 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class CourseGroupServiceImpl implements ICourseGroupService {

    private final CourseGroupMapper baseMapper;

    @Override
    public PageResult<CourseGroupVo> selectPageList(CourseGroupBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CourseGroup> lqw = buildQueryWrapper(bo);
        Page<CourseGroupVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<CourseGroupVo> selectList(CourseGroupBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public CourseGroupVo selectById(Long groupId) {
        return baseMapper.selectVoById(groupId);
    }

    @Override
    public Boolean insertByBo(CourseGroupBo bo) {
        CourseGroup add = MapstructUtils.convert(bo, CourseGroup.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setGroupId(add.getGroupId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CourseGroupBo bo) {
        CourseGroup update = MapstructUtils.convert(bo, CourseGroup.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<CourseGroup> buildQueryWrapper(CourseGroupBo bo) {
        LambdaQueryWrapper<CourseGroup> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getCourseId() != null, CourseGroup::getCourseId, bo.getCourseId());
                lqw.orderByDesc(CourseGroup::getGroupId);
        return lqw;
    }
}
