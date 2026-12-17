package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;
import java.time.LocalDate;

/**
 * 偏差记录 xk_deviation
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_deviation")
public class Deviation extends BaseEntity {

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 学生用户ID
     */
    private Long studentId;

    /**
     * 学生姓名
     */
    private String studentName;

    /**
     * 课程ID
     */
    private Long courseId;

    /**
     * 工种ID
     */
    private Long workTypeId;

    /**
     * 记录教师ID
     */
    private Long teacherId;

    /**
     * 偏差类型（1安全 2规范 3其他）
     */
    private String deviationType;

    /**
     * 偏差描述
     */
    private String deviationContent;

    /**
     * 偏差日期
     */
    private LocalDate deviationDate;
}
