package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.DutiesStudent;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import org.apache.fesod.sheet.annotation.ExcelIgnoreUnannotated;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 学生安排视图对象 xk_duties_student
 *
 * @author xuanke
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = DutiesStudent.class)
public class DutiesStudentVo implements Serializable {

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

    @ExcelProperty(value = "学生姓名")
    /**
     * 学生姓名
     */
    private String studentName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
