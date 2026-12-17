package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseMessage;
import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 定向消息业务对象 xk_message
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = CourseMessage.class, reverseConvertGenerate = false)
public class CourseMessageBo implements Serializable {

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
     * 发送时间
     */
    private LocalDateTime sendTime;
}
