package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseCustomer;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import org.apache.fesod.sheet.annotation.ExcelIgnoreUnannotated;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 选课名单视图对象 xk_course_customer
 *
 * @author xuanke
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CourseCustomer.class)
public class CourseCustomerVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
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

    @ExcelProperty(value = "学号")
    /**
     * 学号
     */
    private String studentNo;

    @ExcelProperty(value = "学生姓名")
    /**
     * 学生姓名
     */
    private String studentName;

    @ExcelProperty(value = "来源（1分配 2自选 3代报名）")
    /**
     * 来源（1分配 2自选 3代报名）
     */
    private String source;

    @ExcelProperty(value = "训练状态（0待训 1在训 2完成）")
    /**
     * 训练状态（0待训 1在训 2完成）
     */
    private String status;

    @ExcelProperty(value = "报名时间")
    /**
     * 报名时间
     */
    private LocalDateTime signTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
