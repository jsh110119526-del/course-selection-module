package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.SemesterWorkType;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 学期工种视图对象 xk_semester_work_type
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = SemesterWorkType.class)
public class SemesterWorkTypeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 学期ID
     */
    private Long semesterId;

    /**
     * 工种ID
     */
    private Long workTypeId;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
