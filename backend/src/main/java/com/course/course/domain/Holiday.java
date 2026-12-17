package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;
import java.time.LocalDate;

/**
 * 学期假期 xk_holiday
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_holiday")
public class Holiday extends BaseEntity {

    /**
     * 主键ID
     */
    @TableId(value = "holiday_id")
    private Long holidayId;

    /**
     * 学期ID
     */
    private Long semesterId;

    /**
     * 假期名称
     */
    private String holidayName;

    /**
     * 开始日期
     */
    private LocalDate startDate;

    /**
     * 结束日期
     */
    private LocalDate endDate;
}
