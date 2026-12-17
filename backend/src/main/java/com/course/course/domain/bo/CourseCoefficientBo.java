package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseCoefficient;
import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 工种系数业务对象 xk_course_coefficient
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = CourseCoefficient.class, reverseConvertGenerate = false)
public class CourseCoefficientBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    @NotBlank(message = "课程ID不能为空")
    /**
     * 课程ID
     */
    private Long courseId;

    /**
     * 工种ID
     */
    private Long workTypeId;

    /**
     * 系数
     */
    private BigDecimal coefficient;
}
