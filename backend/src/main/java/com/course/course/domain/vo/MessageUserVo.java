package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.MessageUser;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 消息接收视图对象 xk_message_user
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = MessageUser.class)
public class MessageUserVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 消息ID
     */
    private Long messageId;

    /**
     * 接收用户ID
     */
    private Long userId;

    /**
     * 已读（0未读 1已读）
     */
    private String isRead;

    /**
     * 阅读时间
     */
    private LocalDateTime readTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
