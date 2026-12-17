package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 课程总评 xk_course_score
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_course_score")
public class CourseScore extends BaseEntity {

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
