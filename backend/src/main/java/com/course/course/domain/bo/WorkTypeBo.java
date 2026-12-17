package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.WorkType;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * 工种业务对象 xk_work_type
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = WorkType.class, reverseConvertGenerate = false)
public class WorkTypeBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long workTypeId;

    /**
     * 父ID（0=根）
     */
    private Long parentId;

    /**
     * 祖级列表
     */
    private String ancestors;

    @NotBlank(message = "工种名称不能为空")
    /**
     * 工种名称
     */
    private String workName;

    /**
     * 排序
     */
    private Integer sortOrder;

    /**
     * 状态（0启用 1停用）
     */
    private String status;
}
