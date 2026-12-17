package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.course.common.core.exception.ServiceException;
import com.course.common.satoken.utils.LoginHelper;
import com.course.course.domain.CourseCustomer;
import com.course.course.domain.CourseLeave;
import com.course.course.domain.CourseMessage;
import com.course.course.domain.MessageUser;
import com.course.course.mapper.CourseCustomerMapper;
import com.course.course.mapper.CourseLeaveMapper;
import com.course.course.mapper.CourseMessageMapper;
import com.course.course.mapper.MessageUserMapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 互动业务（定向消息 / 请假审核）
 * <p>
 * 迁移自老系统 MessageRelease（按学生/课程定向发送，发送时展开到个人收件箱）、
 * LeaveWritten（教师审核回复）。
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class InteractService {

    private final CourseMessageMapper messageMapper;
    private final MessageUserMapper messageUserMapper;
    private final CourseCustomerMapper customerMapper;
    private final CourseLeaveMapper leaveMapper;

    /**
     * 发送定向消息（objType：1指定学生 2课程全体 3分组），展开为个人收件记录。
     *
     * @return 实际送达人数
     */
    @Transactional(rollbackFor = Exception.class)
    public int sendMessage(String objType, Long objId, List<Long> userIds, String title, String content) {
        List<Long> receivers = new ArrayList<>();
        if ("1".equals(objType)) {
            receivers.addAll(userIds == null ? List.of() : userIds);
        } else if ("2".equals(objType)) {
            if (objId == null) {
                throw new ServiceException("课程消息必须指定课程");
            }
            receivers = customerMapper.selectList(new LambdaQueryWrapper<CourseCustomer>()
                    .eq(CourseCustomer::getCourseId, objId))
                .stream().map(CourseCustomer::getUserId).toList();
        } else if ("3".equals(objType)) {
            if (objId == null) {
                throw new ServiceException("分组消息必须指定分组");
            }
            receivers = customerMapper.selectList(new LambdaQueryWrapper<CourseCustomer>()
                    .eq(CourseCustomer::getGroupId, objId))
                .stream().map(CourseCustomer::getUserId).toList();
        } else {
            throw new ServiceException("不支持的消息对象类型");
        }
        receivers = receivers.stream().distinct().toList();
        if (receivers.isEmpty()) {
            throw new ServiceException("没有可送达的接收人");
        }
        CourseMessage message = new CourseMessage();
        message.setObjType(objType);
        message.setObjId(objId);
        message.setTitle(title);
        message.setContent(content);
        message.setSendTime(LocalDateTime.now());
        messageMapper.insert(message);
        for (Long userId : receivers) {
            MessageUser mu = new MessageUser();
            mu.setMessageId(message.getMessageId());
            mu.setUserId(userId);
            mu.setIsRead("0");
            messageUserMapper.insert(mu);
        }
        return receivers.size();
    }

    /**
     * 我的收件箱（消息 + 已读状态）。
     */
    public List<CourseMessage> myMessages() {
        Long userId = LoginHelper.getUserId();
        List<MessageUser> mines = messageUserMapper.selectList(new LambdaQueryWrapper<MessageUser>()
            .eq(MessageUser::getUserId, userId).orderByDesc(MessageUser::getId).last("limit 200"));
        if (mines.isEmpty()) {
            return List.of();
        }
        List<Long> messageIds = mines.stream().map(MessageUser::getMessageId).toList();
        List<CourseMessage> messages = messageMapper.selectBatchIds(messageIds);
        return messages;
    }

    /**
     * 未读数。
     */
    public Long unreadCount() {
        Long userId = LoginHelper.getUserId();
        return messageUserMapper.selectCount(new LambdaQueryWrapper<MessageUser>()
            .eq(MessageUser::getUserId, userId).eq(MessageUser::getIsRead, "0"));
    }

    /**
     * 标记已读（全部或指定消息）。
     */
    @Transactional(rollbackFor = Exception.class)
    public void markRead(List<Long> messageIds) {
        Long userId = LoginHelper.getUserId();
        LambdaQueryWrapper<MessageUser> wrapper = new LambdaQueryWrapper<MessageUser>()
            .eq(MessageUser::getUserId, userId)
            .eq(MessageUser::getIsRead, "0");
        if (messageIds != null && !messageIds.isEmpty()) {
            wrapper.in(MessageUser::getMessageId, messageIds);
        }
        MessageUser upd = new MessageUser();
        upd.setIsRead("1");
        upd.setReadTime(LocalDateTime.now());
        messageUserMapper.update(upd, wrapper);
    }

    /**
     * 教师审核请假（通过/驳回 + 回复，老系统 ReplyLeaveWritten）。
     */
    public void auditLeave(Long leaveId, boolean pass, String reply) {
        CourseLeave leave = leaveMapper.selectById(leaveId);
        if (leave == null) {
            throw new ServiceException("请假记录不存在");
        }
        if (!"0".equals(leave.getStatus())) {
            throw new ServiceException("该请假已审核过");
        }
        CourseLeave upd = new CourseLeave();
        upd.setLeaveId(leaveId);
        upd.setStatus(pass ? "1" : "2");
        upd.setReply(reply);
        upd.setReplyBy(LoginHelper.getUserId());
        upd.setReplyTime(LocalDateTime.now());
        leaveMapper.updateById(upd);
    }

    /**
     * 学生提交请假。
     */
    public void submitLeave(Long courseId, String reason, LocalDateTime startTime, LocalDateTime endTime) {
        Long userId = LoginHelper.getUserId();
        Set<Long> courseUserIds = customerMapper.selectList(new LambdaQueryWrapper<CourseCustomer>()
                .eq(CourseCustomer::getCourseId, courseId))
            .stream().map(CourseCustomer::getUserId).collect(Collectors.toSet());
        if (!courseUserIds.contains(userId)) {
            throw new ServiceException("你不在该课程名单中");
        }
        CourseLeave leave = new CourseLeave();
        leave.setStudentId(userId);
        leave.setCourseId(courseId);
        leave.setLeaveReason(reason);
        leave.setStartTime(startTime);
        leave.setEndTime(endTime);
        leave.setStatus("0");
        leaveMapper.insert(leave);
    }
}
