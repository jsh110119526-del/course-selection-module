package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.CourseScore;
import com.course.course.domain.bo.CourseScoreBo;
import com.course.course.domain.vo.CourseScoreVo;
import com.course.course.mapper.CourseScoreMapper;
import com.course.course.service.ICourseScoreService;

import java.util.Collection;
import java.util.List;

/**
 * 课程总评 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class CourseScoreServiceImpl implements ICourseScoreService {

    private final CourseScoreMapper baseMapper;

    @Override
    public PageResult<CourseScoreVo> selectPageList(CourseScoreBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CourseScore> lqw = buildQueryWrapper(bo);
        Page<CourseScoreVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<CourseScoreVo> selectList(CourseScoreBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public CourseScoreVo selectById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public Boolean insertByBo(CourseScoreBo bo) {
        CourseScore add = MapstructUtils.convert(bo, CourseScore.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CourseScoreBo bo) {
        CourseScore update = MapstructUtils.convert(bo, CourseScore.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<CourseScore> buildQueryWrapper(CourseScoreBo bo) {
        LambdaQueryWrapper<CourseScore> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getCourseId() != null, CourseScore::getCourseId, bo.getCourseId());
        lqw.eq(bo.getStudentId() != null, CourseScore::getStudentId, bo.getStudentId());
        lqw.like(StringUtils.isNotBlank(bo.getStudentName()), CourseScore::getStudentName, bo.getStudentName());
        lqw.eq(StringUtils.isNotBlank(bo.getIsDelayed()), CourseScore::getIsDelayed, bo.getIsDelayed());
        lqw.eq(StringUtils.isNotBlank(bo.getImportFlag()), CourseScore::getImportFlag, bo.getImportFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getLockStatus()), CourseScore::getLockStatus, bo.getLockStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getPublishStatus()), CourseScore::getPublishStatus, bo.getPublishStatus());
                lqw.orderByDesc(CourseScore::getId);
        return lqw;
    }
}
