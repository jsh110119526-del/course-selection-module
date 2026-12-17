package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseCustomer;
import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 选课名单业务对象 xk_course_customer
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = CourseCustomer.class, reverseConvertGenerate = false)
public class CourseCustomerBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    @NotBlank(message = "课程ID不能为空")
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
