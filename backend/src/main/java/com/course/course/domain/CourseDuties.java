package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;


/**
 * 教师安排 xk_course_duties
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_course_duties")
public class CourseDuties extends BaseEntity {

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
     * 教师用户ID
     */
    private Long teacherId;

    /**
     * 教师姓名
     */
    private String teacherName;

    /**
     * 职责（1授课 2主任 3主管）
     */
    private String dutyType;
}
