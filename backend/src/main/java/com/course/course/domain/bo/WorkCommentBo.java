package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.WorkComment;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 评语词条业务对象 xk_work_comment
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = WorkComment.class, reverseConvertGenerate = false)
public class WorkCommentBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    @NotBlank(message = "工种ID不能为空")
    /**
     * 工种ID
     */
    private Long workTypeId;

    @NotBlank(message = "评语内容不能为空")
    /**
     * 评语内容
     */
    private String content;

    /**
     * 排序
     */
    private Integer sortOrder;
}
