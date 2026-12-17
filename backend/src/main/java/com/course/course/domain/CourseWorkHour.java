package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;
import java.math.BigDecimal;

/**
 * 类型工时 xk_course_work_hour
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_course_work_hour")
public class CourseWorkHour extends BaseEntity {

    /**
     * 主键ID
     */
    @TableId(value = "id")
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
}
