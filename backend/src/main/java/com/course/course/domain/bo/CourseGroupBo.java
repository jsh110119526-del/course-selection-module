package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseGroup;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 课程分组业务对象 xk_course_group
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = CourseGroup.class, reverseConvertGenerate = false)
public class CourseGroupBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long groupId;

    @NotBlank(message = "课程ID不能为空")
    /**
     * 课程ID
     */
    private Long courseId;

    @NotBlank(message = "分组名称不能为空")
    /**
     * 分组名称
     */
    private String groupName;

    /**
     * 组容量
     */
    private Integer capacity;
}
