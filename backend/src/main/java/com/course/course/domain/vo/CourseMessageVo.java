package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseMessage;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 定向消息视图对象 xk_message
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = CourseMessage.class)
public class CourseMessageVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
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

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
