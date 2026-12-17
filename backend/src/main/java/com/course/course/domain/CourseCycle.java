package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;
import java.time.LocalDate;

/**
 * 课程周期 xk_course_cycle
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_course_cycle")
public class CourseCycle extends BaseEntity {

    /**
     * 主键ID
     */
    @TableId(value = "cycle_id")
    private Long cycleId;

    /**
     * 课程ID
     */
    private Long courseId;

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
