package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.Holiday;
import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 学期假期业务对象 xk_holiday
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = Holiday.class, reverseConvertGenerate = false)
public class HolidayBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long holidayId;

    @NotBlank(message = "学期ID不能为空")
    /**
     * 学期ID
     */
    private Long semesterId;

    @NotBlank(message = "假期名称不能为空")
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
