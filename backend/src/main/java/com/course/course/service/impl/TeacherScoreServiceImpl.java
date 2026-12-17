package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.TeacherScore;
import com.course.course.domain.bo.TeacherScoreBo;
import com.course.course.domain.vo.TeacherScoreVo;
import com.course.course.mapper.TeacherScoreMapper;
import com.course.course.service.ITeacherScoreService;

import java.util.Collection;
import java.util.List;

/**
 * 学生评教 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class TeacherScoreServiceImpl implements ITeacherScoreService {

    private final TeacherScoreMapper baseMapper;

    @Override
    public PageResult<TeacherScoreVo> selectPageList(TeacherScoreBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TeacherScore> lqw = buildQueryWrapper(bo);
        Page<TeacherScoreVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<TeacherScoreVo> selectList(TeacherScoreBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public TeacherScoreVo selectById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public Boolean insertByBo(TeacherScoreBo bo) {
        TeacherScore add = MapstructUtils.convert(bo, TeacherScore.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(TeacherScoreBo bo) {
        TeacherScore update = MapstructUtils.convert(bo, TeacherScore.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<TeacherScore> buildQueryWrapper(TeacherScoreBo bo) {
        LambdaQueryWrapper<TeacherScore> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getCourseId() != null, TeacherScore::getCourseId, bo.getCourseId());
        lqw.eq(bo.getTeacherId() != null, TeacherScore::getTeacherId, bo.getTeacherId());
        lqw.eq(bo.getStudentId() != null, TeacherScore::getStudentId, bo.getStudentId());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), TeacherScore::getStatus, bo.getStatus());
                lqw.orderByDesc(TeacherScore::getId);
        return lqw;
    }
}
