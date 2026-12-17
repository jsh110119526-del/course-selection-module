package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.TeacherScore;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import org.apache.fesod.sheet.annotation.ExcelIgnoreUnannotated;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 学生评教视图对象 xk_teacher_score
 *
 * @author xuanke
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TeacherScore.class)
public class TeacherScoreVo implements Serializable {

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
     * 被评教师ID
     */
    private Long teacherId;

    /**
     * 评教学生ID
     */
    private Long studentId;

    @ExcelProperty(value = "评分")
    /**
     * 评分
     */
    private BigDecimal score;

    /**
     * 评语
     */
    private String content;

    @ExcelProperty(value = "状态（0正常 1作废）")
    /**
     * 状态（0正常 1作废）
     */
    private String status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
