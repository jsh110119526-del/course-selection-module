package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.Semester;
import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 学期业务对象 xk_semester
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = Semester.class, reverseConvertGenerate = false)
public class SemesterBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long semesterId;

    @NotBlank(message = "学期名称不能为空")
    /**
     * 学期名称
     */
    private String semesterName;

    /**
     * 开始日期
     */
    private LocalDate startDate;

    /**
     * 结束日期
     */
    private LocalDate endDate;

    /**
     * 是否默认学期（0否 1是）
     */
    private String isDefault;

    /**
     * 状态（0进行中 1已归档）
     */
    private String status;

    /**
     * 备注
     */
    private String remark;
}
