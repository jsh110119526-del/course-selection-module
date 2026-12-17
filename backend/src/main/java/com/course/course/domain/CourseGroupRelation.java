package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;


/**
 * 分组关联 xk_course_group_relation
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_course_group_relation")
public class CourseGroupRelation extends BaseEntity {

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 分组ID
     */
    private Long groupId;

    /**
     * 工种ID
     */
    private Long workTypeId;

    /**
     * 周期ID
     */
    private Long cycleId;
}
