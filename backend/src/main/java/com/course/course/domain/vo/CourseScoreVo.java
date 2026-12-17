package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseScore;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import org.apache.fesod.sheet.annotation.ExcelIgnoreUnannotated;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 课程总评视图对象 xk_course_score
 *
 * @author xuanke
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CourseScore.class)
public class CourseScoreVo implements Serializable {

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
     * 学生用户ID
     */
    private Long studentId;

    @ExcelProperty(value = "学生姓名")
    /**
     * 学生姓名
     */
    private String studentName;

    @ExcelProperty(value = "汇总分")
    /**
     * 汇总分
     */
    private BigDecimal totalFraction;

    @ExcelProperty(value = "标准化系数")
    /**
     * 标准化系数
     */
    private BigDecimal standardCoefficient;

    @ExcelProperty(value = "最终成绩")
    /**
     * 最终成绩
     */
    private BigDecimal finalFraction;

    @ExcelProperty(value = "补考成绩")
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

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
