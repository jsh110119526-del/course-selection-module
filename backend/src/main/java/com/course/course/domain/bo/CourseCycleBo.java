package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseCycle;
import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 课程周期业务对象 xk_course_cycle
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = CourseCycle.class, reverseConvertGenerate = false)
public class CourseCycleBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long cycleId;

    @NotBlank(message = "课程ID不能为空")
    /**
     * 课程ID
     */
    private Long courseId;

    @NotBlank(message = "周期名称不能为空")
    /**
     * 周期名称
     */
    private String cycleName;

    /**
     * 开始日期
     */
    private LocalDate startDate;

    /**
     * 结束日期
     */
    private LocalDate endDate;

    /**
     * 排序
     */
    private Integer sortOrder;
}
