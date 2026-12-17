package com.course.course.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.course.common.core.domain.R;
import com.course.common.redis.annotation.RepeatSubmit;
import com.course.course.domain.Course;
import com.course.course.service.impl.StudentPortalService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 学生门户（我的课程 / 选修报名 / 我的成绩 / 评教）
 * <p>
 * 所有接口需登录（学生或教师角色均可），数据按登录人隔离。
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/student")
public class StudentController {

    private final StudentPortalService portalService;

    /**
     * 我的课程（分配 + 自选）
     */
    @GetMapping("/my/courses")
    public R<List<Map<String, Object>>> myCourses() {
        return R.ok(portalService.myCourses());
    }

    /**
     * 可报名选修课
     */
    @GetMapping("/electives")
    public R<List<Course>> availableElectives() {
        return R.ok(portalService.availableElectives());
    }

    /**
     * 选修课自选报名
     */
    @RepeatSubmit()
    @PostMapping("/sign/{courseId}")
    public R<Void> sign(@PathVariable Long courseId) {
        portalService.signCourse(courseId);
        return R.ok();
    }

    /**
     * 我的成绩（已公布）
     */
    @GetMapping("/my/scores")
    public R<List<Map<String, Object>>> myScores() {
        return R.ok(portalService.myScores());
    }

    /**
     * 提交评教
     */
    @RepeatSubmit()
    @PostMapping("/teacherScore")
    public R<Void> submitTeacherScore(@RequestParam Long courseId, @RequestParam Long teacherId,
                                      @RequestParam BigDecimal score,
                                      @RequestParam(required = false) String content) {
        portalService.submitTeacherScore(courseId, teacherId, score, content);
        return R.ok();
    }
}
