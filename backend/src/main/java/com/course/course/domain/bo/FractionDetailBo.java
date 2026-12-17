package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.FractionDetail;
import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 工种明细分业务对象 xk_fraction_detail
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = FractionDetail.class, reverseConvertGenerate = false)
public class FractionDetailBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    @NotBlank(message = "课程ID不能为空")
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
}
