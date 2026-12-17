package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseGroupRelation;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 分组关联业务对象 xk_course_group_relation
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = CourseGroupRelation.class, reverseConvertGenerate = false)
public class CourseGroupRelationBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    @NotBlank(message = "分组ID不能为空")
    /**
     * 分组ID
     */
    private Long groupId;

    /**
     * 工种ID
     */
    private Long workTypeId;

    /**
     * 周期ID
     */
    private Long cycleId;
}
