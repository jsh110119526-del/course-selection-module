package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.TeacherScore;
import java.math.BigDecimal;

import java.io.Serial;
import java.io.Serializable;

/**
 * 学生评教业务对象 xk_teacher_score
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = TeacherScore.class, reverseConvertGenerate = false)
public class TeacherScoreBo implements Serializable {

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

    /**
     * 评分
     */
    private BigDecimal score;

    /**
     * 评语
     */
    private String content;

    /**
     * 状态（0正常 1作废）
     */
    private String status;
}
