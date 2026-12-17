package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseGroupRelation;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 分组关联视图对象 xk_course_group_relation
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = CourseGroupRelation.class)
public class CourseGroupRelationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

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

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
