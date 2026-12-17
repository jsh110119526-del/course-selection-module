package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;


/**
 * 工种 xk_work_type
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_work_type")
public class WorkType extends BaseEntity {

    /**
     * 主键ID
     */
    @TableId(value = "work_type_id")
    private Long workTypeId;

    /**
     * 父ID（0=根）
     */
    private Long parentId;

    /**
     * 祖级列表
     */
    private String ancestors;

    /**
     * 工种名称
     */
    private String workName;

    /**
     * 排序
     */
    private Integer sortOrder;

    /**
     * 状态（0启用 1停用）
     */
    private String status;
}
