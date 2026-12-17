package com.course.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.course.common.mybatis.core.domain.BaseEntity;


/**
 * 学期工种 xk_semester_work_type
 *
 * @author xuanke
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("xk_semester_work_type")
public class SemesterWorkType extends BaseEntity {

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 学期ID
     */
    private Long semesterId;

    /**
     * 工种ID
     */
    private Long workTypeId;
}
