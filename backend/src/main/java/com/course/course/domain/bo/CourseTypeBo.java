package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseType;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 课程类型业务对象 xk_course_type
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = CourseType.class, reverseConvertGenerate = false)
public class CourseTypeBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long courseTypeId;

    @NotBlank(message = "类型名称不能为空")
    /**
     * 类型名称
     */
    private String typeName;

    /**
     * 排序
     */
    private Integer sortOrder;

    /**
     * 状态（0启用 1停用）
     */
    private String status;

    /**
     * 备注
     */
    private String remark;
}
