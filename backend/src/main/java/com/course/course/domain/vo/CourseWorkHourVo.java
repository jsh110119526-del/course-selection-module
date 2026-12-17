package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseWorkHour;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * 类型工时视图对象 xk_course_work_hour
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = CourseWorkHour.class)
public class CourseWorkHourVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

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

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
