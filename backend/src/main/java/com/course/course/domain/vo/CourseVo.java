package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.Course;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import org.apache.fesod.sheet.annotation.ExcelIgnoreUnannotated;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 课程视图对象 xk_course
 *
 * @author xuanke
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Course.class)
public class CourseVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long courseId;

    /**
     * 学期ID
     */
    private Long semesterId;

    /**
     * 课程类型ID
     */
    private Long courseTypeId;

    @ExcelProperty(value = "课程编号")
    /**
     * 课程编号
     */
    private String courseCode;

    @ExcelProperty(value = "课程名称")
    /**
     * 课程名称
     */
    private String courseName;

    @ExcelProperty(value = "课程性质（1必修分配 2选修报名）")
    /**
     * 课程性质（1必修分配 2选修报名）
     */
    private String courseNature;

    @ExcelProperty(value = "学分")
    /**
     * 学分
     */
    private BigDecimal credit;

    @ExcelProperty(value = "总学时")
    /**
     * 总学时
     */
    private BigDecimal totalHours;

    /**
     * 封面
     */
    private String coverUrl;

    /**
     * 课程简介
     */
    private String description;

    @ExcelProperty(value = "容量上限")
    /**
     * 容量上限
     */
    private Integer capacity;

    @ExcelProperty(value = "开课状态（0未开课 1已开课）")
    /**
     * 开课状态（0未开课 1已开课）
     */
    private String openStatus;

    @ExcelProperty(value = "发布状态（0未发布 1已发布）")
    /**
     * 发布状态（0未发布 1已发布）
     */
    private String publishStatus;

    /**
     * 报名开始时间
     */
    private LocalDateTime signStartTime;

    /**
     * 报名结束时间
     */
    private LocalDateTime signEndTime;

    /**
     * 报名顺序规则（1先到先得 2按名单）
     */
    private String signOrder;

    /**
     * 分组数
     */
    private Integer groupCount;

    /**
     * 每组容量
     */
    private Integer groupCapacity;

    /**
     * 允许自选教师（0否 1是）
     */
    private String teacherSelectFlag;

    /**
     * 自选教师开始时间
     */
    private LocalDateTime teacherSelectStart;

    /**
     * 自选教师结束时间
     */
    private LocalDateTime teacherSelectEnd;

    /**
     * 状态（0正常 1停用）
     */
    private String status;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
