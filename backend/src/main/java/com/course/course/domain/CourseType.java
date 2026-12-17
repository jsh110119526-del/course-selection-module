package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;


/**
 * 课程类型 xk_course_type
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_course_type")
public class CourseType extends BaseEntity {

    /**
     * 主键ID
     */
    @TableId(value = "course_type_id")
    private Long courseTypeId;

    /**
     * 类型名称
     */
    private String typeName;

    /**
     * 排序
     */
    private Integer sortOrder;

    /**
     * 状态（0启用 1停用）
     */
    private String status;

    /**
     * 备注
     */
    private String remark;
}
