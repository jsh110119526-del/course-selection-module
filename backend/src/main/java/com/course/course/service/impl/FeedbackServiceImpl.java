package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.Feedback;
import com.course.course.domain.bo.FeedbackBo;
import com.course.course.domain.vo.FeedbackVo;
import com.course.course.mapper.FeedbackMapper;
import com.course.course.service.IFeedbackService;

import java.util.Collection;
import java.util.List;

/**
 * 意见反馈 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class FeedbackServiceImpl implements IFeedbackService {

    private final FeedbackMapper baseMapper;

    @Override
    public PageResult<FeedbackVo> selectPageList(FeedbackBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Feedback> lqw = buildQueryWrapper(bo);
        Page<FeedbackVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<FeedbackVo> selectList(FeedbackBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public FeedbackVo selectById(Long feedbackId) {
        return baseMapper.selectVoById(feedbackId);
    }

    @Override
    public Boolean insertByBo(FeedbackBo bo) {
        Feedback add = MapstructUtils.convert(bo, Feedback.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setFeedbackId(add.getFeedbackId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(FeedbackBo bo) {
        Feedback update = MapstructUtils.convert(bo, Feedback.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<Feedback> buildQueryWrapper(FeedbackBo bo) {
        LambdaQueryWrapper<Feedback> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getUserId() != null, Feedback::getUserId, bo.getUserId());
        lqw.like(StringUtils.isNotBlank(bo.getUserName()), Feedback::getUserName, bo.getUserName());
        lqw.like(StringUtils.isNotBlank(bo.getTitle()), Feedback::getTitle, bo.getTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), Feedback::getStatus, bo.getStatus());
                lqw.orderByDesc(Feedback::getFeedbackId);
        return lqw;
    }
}
