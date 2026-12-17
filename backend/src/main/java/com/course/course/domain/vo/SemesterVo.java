package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.Semester;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;
import org.apache.fesod.sheet.annotation.ExcelIgnoreUnannotated;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 学期视图对象 xk_semester
 *
 * @author xuanke
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Semester.class)
public class SemesterVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long semesterId;

    @ExcelProperty(value = "学期名称")
    /**
     * 学期名称
     */
    private String semesterName;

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
     * 是否默认学期（0否 1是）
     */
    private String isDefault;

    @ExcelProperty(value = "状态（0进行中 1已归档）")
    /**
     * 状态（0进行中 1已归档）
     */
    private String status;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
