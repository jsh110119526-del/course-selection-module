package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseWorkHour;
import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 类型工时业务对象 xk_course_work_hour
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = CourseWorkHour.class, reverseConvertGenerate = false)
public class CourseWorkHourBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    @NotBlank(message = "学期ID不能为空")
    /**
     * 学期ID
     */
    private Long semesterId;

    /**
     * 课程类型ID
     */
    private Long courseTypeId;

    /**
     * 工种ID
     */
    private Long workTypeId;

    /**
     * 工时
     */
    private BigDecimal workHours;
}
