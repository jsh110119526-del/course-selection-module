package com.course.course.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.course.common.core.domain.R;
import com.course.common.log.annotation.Log;
import com.course.common.log.enums.BusinessType;
import com.course.common.redis.annotation.RepeatSubmit;
import com.course.course.domain.CourseMessage;
import com.course.course.service.impl.InteractService;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 互动业务（定向消息发送 / 请假审核 / 我的收件箱）
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/interact")
public class InteractController {

    private final InteractService interactService;

    /**
     * 发送定向消息（objType 1学生 2课程 3分组）
     */
    @SaCheckPermission("xk:message:add")
    @Log(title = "消息发布", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/message/send")
    public R<String> send(@RequestParam String objType,
                          @RequestParam(required = false) Long objId,
                          @RequestParam(required = false) List<Long> userIds,
                          @RequestBody CourseMessage message) {
        int count = interactService.sendMessage(objType, objId, userIds,
            message.getTitle(), message.getContent());
        return R.ok("已发送给 " + count + " 人");
    }

    /**
     * 我的收件箱
     */
    @GetMapping("/message/my")
    public R<List<CourseMessage>> myMessages() {
        return R.ok(interactService.myMessages());
    }

    /**
     * 未读数
     */
    @GetMapping("/message/unread")
    public R<Long> unreadCount() {
        return R.ok(interactService.unreadCount());
    }

    /**
     * 标记已读
     */
    @PutMapping("/message/read")
    public R<Void> markRead(@RequestBody(required = false) List<Long> messageIds) {
        interactService.markRead(messageIds);
        return R.ok();
    }

    /**
     * 审核请假
     */
    @SaCheckPermission("xk:leave:edit")
    @Log(title = "请假审核", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/leave/audit")
    public R<Void> auditLeave(@RequestParam Long leaveId, @RequestParam boolean pass,
                              @RequestParam(required = false) String reply) {
        interactService.auditLeave(leaveId, pass, reply);
        return R.ok();
    }

    /**
     * 学生提交请假
     */
    @RepeatSubmit()
    @PostMapping("/leave/submit")
    public R<Void> submitLeave(@RequestParam Long courseId, @RequestParam String reason,
                               @RequestParam LocalDateTime startTime, @RequestParam LocalDateTime endTime) {
        interactService.submitLeave(courseId, reason, startTime, endTime);
        return R.ok();
    }
}
