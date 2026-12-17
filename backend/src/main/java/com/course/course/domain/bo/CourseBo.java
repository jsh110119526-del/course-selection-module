package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.Course;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 课程业务对象 xk_course
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = Course.class, reverseConvertGenerate = false)
public class CourseBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long courseId;

    @NotBlank(message = "学期ID不能为空")
    /**
     * 学期ID
     */
    private Long semesterId;

    /**
     * 课程类型ID
     */
    private Long courseTypeId;

    /**
     * 课程编号
     */
    private String courseCode;

    @NotBlank(message = "课程名称不能为空")
    /**
     * 课程名称
     */
    private String courseName;

    /**
     * 课程性质（1必修分配 2选修报名）
     */
    private String courseNature;

    /**
     * 学分
     */
    private BigDecimal credit;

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

    /**
     * 容量上限
     */
    private Integer capacity;

    /**
     * 开课状态（0未开课 1已开课）
     */
    private String openStatus;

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
}
