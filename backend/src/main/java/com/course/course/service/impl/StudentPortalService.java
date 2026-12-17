package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.satoken.utils.LoginHelper;
import com.course.course.domain.Course;
import com.course.course.domain.CourseCustomer;
import com.course.course.domain.CourseScore;
import com.course.course.domain.TeacherScore;
import com.course.course.mapper.CourseCustomerMapper;
import com.course.course.mapper.CourseMapper;
import com.course.course.mapper.CourseScoreMapper;
import com.course.course.mapper.TeacherScoreMapper;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 学生门户（我的课程 / 选修报名 / 我的成绩 / 评教）
 * <p>
 * 迁移自老系统 CourseReception 前台核心：
 * 课程列表由 CourseCustomer（分配）决定；选修课在报名窗口内自选；成绩公布后可见。
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class StudentPortalService {

    private final CourseCustomerMapper customerMapper;
    private final CourseMapper courseMapper;
    private final CourseScoreMapper scoreMapper;
    private final TeacherScoreMapper teacherScoreMapper;
    private final CourseOpsService courseOpsService;

    /**
     * 我的课程（分配 + 自选报名合并视角）。
     */
    public List<Map<String, Object>> myCourses() {
        Long userId = LoginHelper.getUserId();
        List<CourseCustomer> customers = customerMapper.selectList(new LambdaQueryWrapper<CourseCustomer>()
            .eq(CourseCustomer::getUserId, userId));
        if (customers.isEmpty()) {
            return List.of();
        }
        Map<Long, Course> courseMap = courseMapper.selectBatchIds(
                customers.stream().map(CourseCustomer::getCourseId).toList())
            .stream().collect(Collectors.toMap(Course::getCourseId, Function.identity()));
        List<Map<String, Object>> rows = new ArrayList<>();
        for (CourseCustomer c : customers) {
            Course course = courseMap.get(c.getCourseId());
            if (course == null) {
                continue;
            }
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("customer", c);
            row.put("courseId", course.getCourseId());
            row.put("courseName", course.getCourseName());
            row.put("courseNature", course.getCourseNature());
            row.put("credit", course.getCredit());
            row.put("totalHours", course.getTotalHours());
            row.put("description", course.getDescription());
            rows.add(row);
        }
        return rows;
    }

    /**
     * 可报名的选修课列表（已发布 + 报名窗口内 + 当前默认学期，剔除已报）。
     */
    public List<Course> availableElectives() {
        Long userId = LoginHelper.getUserId();
        LocalDateTime now = LocalDateTime.now();
        List<Course> courses = courseMapper.selectList(new LambdaQueryWrapper<Course>()
            .eq(Course::getCourseNature, "2")
            .eq(Course::getPublishStatus, "1")
            .eq(Course::getStatus, "0"));
        List<Long> signedCourseIds = customerMapper.selectList(new LambdaQueryWrapper<CourseCustomer>()
                .eq(CourseCustomer::getUserId, userId))
            .stream().map(CourseCustomer::getCourseId).toList();
        return courses.stream()
            .filter(c -> c.getSignStartTime() == null || !now.isBefore(c.getSignStartTime()))
            .filter(c -> c.getSignEndTime() == null || !now.isAfter(c.getSignEndTime()))
            .filter(c -> !signedCourseIds.contains(c.getCourseId()))
            .toList();
    }

    /**
     * 学生自选报名（窗口/容量校验在 CourseOpsService.selfSign）。
     */
    public void signCourse(Long courseId) {
        courseOpsService.selfSign(courseId, LoginHelper.getUserId());
    }

    /**
     * 我的成绩（仅公布后的课程总评）。
     */
    public List<Map<String, Object>> myScores() {
        Long userId = LoginHelper.getUserId();
        List<CourseScore> scores = scoreMapper.selectList(new LambdaQueryWrapper<CourseScore>()
            .eq(CourseScore::getStudentId, userId)
            .eq(CourseScore::getPublishStatus, "1"));
        if (scores.isEmpty()) {
            return List.of();
        }
        Map<Long, Course> courseMap = courseMapper.selectBatchIds(
                scores.stream().map(CourseScore::getCourseId).toList())
            .stream().collect(Collectors.toMap(Course::getCourseId, Function.identity()));
        List<Map<String, Object>> rows = new ArrayList<>();
        for (CourseScore s : scores) {
            Course course = courseMap.get(s.getCourseId());
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("courseId", s.getCourseId());
            row.put("courseName", course == null ? null : course.getCourseName());
            row.put("totalFraction", s.getTotalFraction());
            row.put("finalFraction", s.getFinalFraction());
            row.put("makeupFraction", s.getMakeupFraction());
            row.put("calcTime", s.getCalcTime());
            rows.add(row);
        }
        return rows;
    }

    /**
     * 学生提交评教（每课程每教师一次）。
     */
    public void submitTeacherScore(Long courseId, Long teacherId, BigDecimal score, String content) {
        Long userId = LoginHelper.getUserId();
        Long exists = teacherScoreMapper.selectCount(new LambdaQueryWrapper<TeacherScore>()
            .eq(TeacherScore::getCourseId, courseId)
            .eq(TeacherScore::getTeacherId, teacherId)
            .eq(TeacherScore::getStudentId, userId)
            .eq(TeacherScore::getStatus, "0"));
        if (exists > 0) {
            throw new com.course.common.core.exception.ServiceException("你已评价过该教师");
        }
        TeacherScore ts = new TeacherScore();
        ts.setCourseId(courseId);
        ts.setTeacherId(teacherId);
        ts.setStudentId(userId);
        ts.setScore(score);
        ts.setContent(content);
        ts.setStatus("0");
        teacherScoreMapper.insert(ts);
    }
}
