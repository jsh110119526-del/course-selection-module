package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;


/**
 * 评语词条 xk_work_comment
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_work_comment")
public class WorkComment extends BaseEntity {

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 工种ID
     */
    private Long workTypeId;

    /**
     * 评语内容
     */
    private String content;

    /**
     * 排序
     */
    private Integer sortOrder;
}
