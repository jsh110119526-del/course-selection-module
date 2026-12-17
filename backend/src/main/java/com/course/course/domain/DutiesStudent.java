package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;


/**
 * 学生安排 xk_duties_student
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_duties_student")
public class DutiesStudent extends BaseEntity {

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
     * 分组ID
     */
    private Long groupId;

    /**
     * 教师用户ID
     */
    private Long teacherId;

    /**
     * 学生用户ID
     */
    private Long studentId;

    /**
     * 学生姓名
     */
    private String studentName;
}
