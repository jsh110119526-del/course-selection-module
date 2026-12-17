package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseDuties;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import org.apache.fesod.sheet.annotation.ExcelIgnoreUnannotated;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 教师安排视图对象 xk_course_duties
 *
 * @author xuanke
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CourseDuties.class)
public class CourseDutiesVo implements Serializable {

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
     * 教师用户ID
     */
    private Long teacherId;

    @ExcelProperty(value = "教师姓名")
    /**
     * 教师姓名
     */
    private String teacherName;

    @ExcelProperty(value = "职责（1授课 2主任 3主管）")
    /**
     * 职责（1授课 2主任 3主管）
     */
    private String dutyType;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
