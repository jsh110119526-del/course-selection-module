package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseScore;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 课程总评业务对象 xk_course_score
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = CourseScore.class, reverseConvertGenerate = false)
public class CourseScoreBo implements Serializable {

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
     * 学生用户ID
     */
    private Long studentId;

    /**
     * 学生姓名
     */
    private String studentName;

    /**
     * 汇总分
     */
    private BigDecimal totalFraction;

    /**
     * 标准化系数
     */
    private BigDecimal standardCoefficient;

    /**
     * 最终成绩
     */
    private BigDecimal finalFraction;

    /**
     * 补考成绩
     */
    private BigDecimal makeupFraction;

    /**
     * 缓交（0否 1是）
     */
    private String isDelayed;

    /**
     * 导入总评（0否 1是）
     */
    private String importFlag;

    /**
     * 锁定（0未锁 1锁定）
     */
    private String lockStatus;

    /**
     * 公布（0未公布 1已公布）
     */
    private String publishStatus;

    /**
     * 最近计算时间
     */
    private LocalDateTime calcTime;
}
