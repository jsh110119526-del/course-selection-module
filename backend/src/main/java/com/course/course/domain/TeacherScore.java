package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;
import java.math.BigDecimal;

/**
 * 学生评教 xk_teacher_score
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_teacher_score")
public class TeacherScore extends BaseEntity {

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
