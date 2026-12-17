package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.Feedback;
import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 意见反馈业务对象 xk_feedback
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = Feedback.class, reverseConvertGenerate = false)
public class FeedbackBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long feedbackId;

    /**
     * 提交用户ID
     */
    private Long userId;

    /**
     * 提交人姓名
     */
    private String userName;

    @NotBlank(message = "标题不能为空")
    /**
     * 标题
     */
    private String title;

    @NotBlank(message = "内容不能为空")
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
