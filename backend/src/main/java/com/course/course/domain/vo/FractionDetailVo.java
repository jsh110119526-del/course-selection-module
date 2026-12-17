package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.FractionDetail;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import org.apache.fesod.sheet.annotation.ExcelIgnoreUnannotated;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 工种明细分视图对象 xk_fraction_detail
 *
 * @author xuanke
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = FractionDetail.class)
public class FractionDetailVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 课程ID
     */
    private Long courseId;

    /**
     * 工种ID
     */
    private Long workTypeId;

    /**
     * 学生用户ID
     */
    private Long studentId;

    /**
     * 录入教师ID
     */
    private Long teacherId;

    @ExcelProperty(value = "明细分")
    /**
     * 明细分
     */
    private BigDecimal fraction;

    /**
     * 教师评语
     */
    private String comment;

    /**
     * 只读锁定（0可改 1锁定）
     */
    private String isReadonly;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
