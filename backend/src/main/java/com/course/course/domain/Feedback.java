package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;
import java.time.LocalDateTime;

/**
 * 意见反馈 xk_feedback
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_feedback")
public class Feedback extends BaseEntity {

    /**
     * 主键ID
     */
    @TableId(value = "feedback_id")
    private Long feedbackId;

    /**
     * 提交用户ID
     */
    private Long userId;

    /**
     * 提交人姓名
     */
    private String userName;

    /**
     * 标题
     */
    private String title;

    /**
     * 内容
     */
    private String content;

    /**
     * 状态（0未处理 1已回复）
     */
    private String status;

    /**
     * 回复
     */
    private String reply;

    /**
     * 回复人
     */
    private Long replyBy;

    /**
     * 回复时间
     */
    private LocalDateTime replyTime;
}
