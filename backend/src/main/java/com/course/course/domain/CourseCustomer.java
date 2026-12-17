package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;
import java.time.LocalDateTime;

/**
 * 选课名单 xk_course_customer
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_course_customer")
public class CourseCustomer extends BaseEntity {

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
     * 周期ID
     */
    private Long cycleId;

    /**
     * 分组ID
     */
    private Long groupId;

    /**
     * 学生用户ID
     */
    private Long userId;

    /**
     * 学号
     */
    private String studentNo;

    /**
     * 学生姓名
     */
    private String studentName;

    /**
     * 来源（1分配 2自选 3代报名）
     */
    private String source;

    /**
     * 训练状态（0待训 1在训 2完成）
     */
    private String status;

    /**
     * 报名时间
     */
    private LocalDateTime signTime;
}
