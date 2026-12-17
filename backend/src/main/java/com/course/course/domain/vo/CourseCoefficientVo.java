package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseCoefficient;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * 工种系数视图对象 xk_course_coefficient
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = CourseCoefficient.class)
public class CourseCoefficientVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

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

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
