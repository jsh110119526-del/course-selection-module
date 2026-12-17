package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.FeedbackBo;
import com.course.course.domain.vo.FeedbackVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 意见反馈 服务接口
 *
 * @author xuanke
 */
public interface IFeedbackService {

    /**
     * 分页查询意见反馈列表
     */
    PageResult<FeedbackVo> selectPageList(FeedbackBo bo, PageQuery pageQuery);

    /**
     * 查询意见反馈列表（不分页）
     */
    List<FeedbackVo> selectList(FeedbackBo bo);

    /**
     * 查询意见反馈详情
     */
    FeedbackVo selectById(Long feedbackId);

    /**
     * 新增意见反馈
     */
    Boolean insertByBo(FeedbackBo bo);

    /**
     * 修改意见反馈
     */
    Boolean updateByBo(FeedbackBo bo);

    /**
     * 批量删除意见反馈
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
