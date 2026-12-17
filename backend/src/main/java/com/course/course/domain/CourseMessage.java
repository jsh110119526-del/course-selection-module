package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;
import java.time.LocalDateTime;

/**
 * 定向消息 xk_message
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_message")
public class CourseMessage extends BaseEntity {

    /**
     * 主键ID
     */
    @TableId(value = "message_id")
    private Long messageId;

    /**
     * 对象类型（1学生 2课程 3分组）
     */
    private String objType;

    /**
     * 对象ID
     */
    private Long objId;

    /**
     * 标题
     */
    private String title;

    /**
     * 内容
     */
    private String content;

    /**
     * 发送时间
     */
    private LocalDateTime sendTime;
}
