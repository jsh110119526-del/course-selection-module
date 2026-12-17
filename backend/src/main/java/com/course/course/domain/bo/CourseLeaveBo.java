package com.course.course.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import com.course.course.domain.CourseLeave;
import java.time.LocalDateTime;

import java.io.Serial;
import java.io.Serializable;

/**
 * 学生请假业务对象 xk_leave
 *
 * @author xuanke
 */
@Data
@AutoMapper(target = CourseLeave.class, reverseConvertGenerate = false)
public class CourseLeaveBo implements Serializable {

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
}
