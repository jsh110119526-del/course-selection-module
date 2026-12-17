package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseGroup;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 课程分组视图对象 xk_course_group
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = CourseGroup.class)
public class CourseGroupVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long groupId;

    /**
     * 课程ID
     */
    private Long courseId;

    /**
     * 分组名称
     */
    private String groupName;

    /**
     * 组容量
     */
    private Integer capacity;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
