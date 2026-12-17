package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.DutiesStudent;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 学生安排业务对象 xk_duties_student
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = DutiesStudent.class, reverseConvertGenerate = false)
public class DutiesStudentBo implements Serializable {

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
     * 工种ID
     */
    private Long workTypeId;

    /**
     * 分组ID
     */
    private Long groupId;

    /**
     * 教师用户ID
     */
    private Long teacherId;

    /**
     * 学生用户ID
     */
    private Long studentId;

    /**
     * 学生姓名
     */
    private String studentName;
}
