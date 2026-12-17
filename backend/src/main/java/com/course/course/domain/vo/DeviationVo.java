package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.Deviation;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;
import org.apache.fesod.sheet.annotation.ExcelIgnoreUnannotated;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 偏差记录视图对象 xk_deviation
 *
 * @author xuanke
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Deviation.class)
public class DeviationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 学生用户ID
     */
    private Long studentId;

    @ExcelProperty(value = "学生姓名")
    /**
     * 学生姓名
     */
    private String studentName;

    /**
     * 课程ID
     */
    private Long courseId;

    /**
     * 工种ID
     */
    private Long workTypeId;

    /**
     * 记录教师ID
     */
    private Long teacherId;

    @ExcelProperty(value = "偏差类型（1安全 2规范 3其他）")
    /**
     * 偏差类型（1安全 2规范 3其他）
     */
    private String deviationType;

    @ExcelProperty(value = "偏差描述")
    /**
     * 偏差描述
     */
    private String deviationContent;

    @ExcelProperty(value = "偏差日期")
    /**
     * 偏差日期
     */
    private LocalDate deviationDate;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
