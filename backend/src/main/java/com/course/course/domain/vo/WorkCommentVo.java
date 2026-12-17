package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.WorkComment;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 评语词条视图对象 xk_work_comment
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = WorkComment.class)
public class WorkCommentVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 工种ID
     */
    private Long workTypeId;

    /**
     * 评语内容
     */
    private String content;

    /**
     * 排序
     */
    private Integer sortOrder;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
