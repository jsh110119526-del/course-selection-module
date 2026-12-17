package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.SemesterWorkType;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 学期工种业务对象 xk_semester_work_type
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = SemesterWorkType.class, reverseConvertGenerate = false)
public class SemesterWorkTypeBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    @NotBlank(message = "学期ID不能为空")
    /**
     * 学期ID
     */
    private Long semesterId;

    /**
     * 工种ID
     */
    private Long workTypeId;
}
