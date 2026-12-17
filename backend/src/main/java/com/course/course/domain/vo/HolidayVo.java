package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.Holiday;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;
import org.apache.fesod.sheet.annotation.ExcelIgnoreUnannotated;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 学期假期视图对象 xk_holiday
 *
 * @author xuanke
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Holiday.class)
public class HolidayVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long holidayId;

    /**
     * 学期ID
     */
    private Long semesterId;

    @ExcelProperty(value = "假期名称")
    /**
     * 假期名称
     */
    private String holidayName;

    @ExcelProperty(value = "开始日期")
    /**
     * 开始日期
     */
    private LocalDate startDate;

    @ExcelProperty(value = "结束日期")
    /**
     * 结束日期
     */
    private LocalDate endDate;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
