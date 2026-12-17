package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;
import java.math.BigDecimal;

/**
 * 工种明细分 xk_fraction_detail
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_fraction_detail")
public class FractionDetail extends BaseEntity {

    /**
     * 主键ID
     */
    @TableId(value = "id")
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
