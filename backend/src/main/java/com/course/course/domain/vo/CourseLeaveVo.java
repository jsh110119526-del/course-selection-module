package com.course.course.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseLeave;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import org.apache.fesod.sheet.annotation.ExcelIgnoreUnannotated;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 学生请假视图对象 xk_leave
 *
 * @author xuanke
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CourseLeave.class)
public class CourseLeaveVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long leaveId;

    /**
     * 学生用户ID
     */
    private Long studentId;

    @ExcelProperty(value = "学生姓名")
    /**
     * 学生姓名
     */
    private String studentName;

    /**
     * 课程ID
     */
    private Long courseId;

    /**
     * 请假事由
     */
    private String leaveReason;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 附件（预留）
     */
    private String attachment;

    @ExcelProperty(value = "状态（0待审 1通过 2驳回）")
    /**
     * 状态（0待审 1通过 2驳回）
     */
    private String status;

    /**
     * 审核回复
     */
    private String reply;

    /**
     * 审核人
     */
    private Long replyBy;

    /**
     * 审核时间
     */
    private LocalDateTime replyTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
