package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;
import java.time.LocalDate;

/**
 * 学期 xk_semester
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_semester")
public class Semester extends BaseEntity {

    /**
     * 主键ID
     */
    @TableId(value = "semester_id")
    private Long semesterId;

    /**
     * 学期名称
     */
    private String semesterName;

    /**
     * 开始日期
     */
    private LocalDate startDate;

    /**
     * 结束日期
     */
    private LocalDate endDate;

    /**
     * 是否默认学期（0否 1是）
     */
    private String isDefault;

    /**
     * 状态（0进行中 1已归档）
     */
    private String status;

    /**
     * 备注
     */
    private String remark;
}
