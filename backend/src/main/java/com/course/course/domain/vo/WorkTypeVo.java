package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.WorkType;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import org.apache.fesod.sheet.annotation.ExcelIgnoreUnannotated;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 工种视图对象 xk_work_type
 *
 * @author xuanke
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = WorkType.class)
public class WorkTypeVo implements Serializable {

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

    @ExcelProperty(value = "工种名称")
    /**
     * 工种名称
     */
    private String workName;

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
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 子工种
     */
    private List<WorkTypeVo> children;
}
