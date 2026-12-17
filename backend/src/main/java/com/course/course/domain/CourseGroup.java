package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;


/**
 * 课程分组 xk_course_group
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_course_group")
public class CourseGroup extends BaseEntity {

    /**
     * 主键ID
     */
    @TableId(value = "group_id")
    private Long groupId;

    /**
     * 课程ID
     */
    private Long courseId;

    /**
     * 分组名称
     */
    private String groupName;

    /**
     * 组容量
     */
    private Integer capacity;
}
