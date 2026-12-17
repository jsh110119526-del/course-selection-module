package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.Deviation;
import java.time.LocalDate;

import java.io.Serial;
import java.io.Serializable;

/**
 * 偏差记录业务对象 xk_deviation
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = Deviation.class, reverseConvertGenerate = false)
public class DeviationBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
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
