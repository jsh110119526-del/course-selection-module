package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseType;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import org.apache.fesod.sheet.annotation.ExcelIgnoreUnannotated;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 课程类型视图对象 xk_course_type
 *
 * @author xuanke
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CourseType.class)
public class CourseTypeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long courseTypeId;

    @ExcelProperty(value = "类型名称")
    /**
     * 类型名称
     */
    private String typeName;

    @ExcelProperty(value = "排序")
    /**
     * 排序
     */
    private Integer sortOrder;

    @ExcelProperty(value = "状态（0启用 1停用）")
    /**
     * 状态（0启用 1停用）
     */
    private String status;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
