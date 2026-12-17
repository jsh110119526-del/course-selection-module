package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.WorkComment;
import com.course.course.domain.bo.WorkCommentBo;
import com.course.course.domain.vo.WorkCommentVo;
import com.course.course.mapper.WorkCommentMapper;
import com.course.course.service.IWorkCommentService;

import java.util.Collection;
import java.util.List;

/**
 * 评语词条 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class WorkCommentServiceImpl implements IWorkCommentService {

    private final WorkCommentMapper baseMapper;

    @Override
    public PageResult<WorkCommentVo> selectPageList(WorkCommentBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<WorkComment> lqw = buildQueryWrapper(bo);
        Page<WorkCommentVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<WorkCommentVo> selectList(WorkCommentBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public WorkCommentVo selectById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public Boolean insertByBo(WorkCommentBo bo) {
        WorkComment add = MapstructUtils.convert(bo, WorkComment.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(WorkCommentBo bo) {
        WorkComment update = MapstructUtils.convert(bo, WorkComment.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<WorkComment> buildQueryWrapper(WorkCommentBo bo) {
        LambdaQueryWrapper<WorkComment> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getWorkTypeId() != null, WorkComment::getWorkTypeId, bo.getWorkTypeId());
        lqw.like(StringUtils.isNotBlank(bo.getContent()), WorkComment::getContent, bo.getContent());
                lqw.orderByDesc(WorkComment::getId);
        return lqw;
    }
}
