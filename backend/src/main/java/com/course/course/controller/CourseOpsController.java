package com.course.course.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.course.common.core.domain.R;
import com.course.common.log.annotation.Log;
import com.course.common.log.enums.BusinessType;
import com.course.common.redis.annotation.RepeatSubmit;
import com.course.course.domain.CourseCoefficient;
import com.course.course.domain.CourseCycle;
import com.course.course.domain.CourseGroupRelation;
import com.course.course.service.impl.CourseOpsService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 课程业务（发布流程 / 批量分配 / 代报名 / 排师排生 / 周期系数批量）
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/ops")
public class CourseOpsController {

    private final CourseOpsService opsService;

    /**
     * 开课
     */
    @SaCheckPermission("xk:course:edit")
    @Log(title = "课程管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/{courseId}/open")
    public R<Void> open(@PathVariable Long courseId) {
        opsService.openCourse(courseId);
        return R.ok();
    }

    /**
     * 发布（学生端可见）
     */
    @SaCheckPermission("xk:course:edit")
    @Log(title = "课程管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/{courseId}/publish")
    public R<Void> publish(@PathVariable Long courseId) {
        opsService.publishCourse(courseId);
        return R.ok();
    }

    /**
     * 停止发布
     */
    @SaCheckPermission("xk:course:edit")
    @Log(title = "课程管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/{courseId}/stop")
    public R<Void> stop(@PathVariable Long courseId) {
        opsService.stopCourse(courseId);
        return R.ok();
    }

    /**
     * Excel 批量分配学生（学号/姓名）
     */
    @SaCheckPermission("xk:customer:add")
    @Log(title = "选课名单", businessType = BusinessType.IMPORT)
    @PostMapping(value = "/importCustomers", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public R<String> importCustomers(@RequestPart("file") MultipartFile file,
                                     @RequestParam Long courseId,
                                     @RequestParam(required = false) Long cycleId,
                                     @RequestParam(required = false) Long groupId) throws Exception {
        return R.ok(opsService.importCustomers(file, courseId, cycleId, groupId));
    }

    /**
     * 分配导入模板
     */
    @SaCheckPermission("xk:customer:add")
    @PostMapping("/importCustomersTemplate")
    public void importCustomersTemplate(jakarta.servlet.http.HttpServletResponse response) {
        com.course.common.excel.utils.ExcelBuilder.of(new ArrayList<CourseOpsService.CustomerImportRow>(),
                CourseOpsService.CustomerImportRow.class).sheetName("分配名单").toResponse(response);
    }

    /**
     * 管理员代报名（批量）
     */
    @SaCheckPermission("xk:customer:add")
    @Log(title = "代报名", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/sign")
    public R<String> signUp(@RequestParam Long courseId, @RequestBody List<Long> userIds) {
        return R.ok("已为 " + opsService.signUpForStudents(courseId, userIds) + " 名学生完成报名");
    }

    /**
     * 周期整批保存
     */
    @SaCheckPermission("xk:cycle:edit")
    @Log(title = "课程周期", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/cycles/{courseId}")
    public R<Void> batchSaveCycles(@PathVariable Long courseId, @RequestBody List<CourseCycle> cycles) {
        opsService.batchSaveCycles(courseId, cycles);
        return R.ok();
    }

    /**
     * 工种系数整批保存
     */
    @SaCheckPermission("xk:coefficient:edit")
    @Log(title = "工种系数", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/coefficients/{courseId}")
    public R<Void> batchSaveCoefficients(@PathVariable Long courseId, @RequestBody List<CourseCoefficient> coefficients) {
        opsService.batchSaveCoefficients(courseId, coefficients);
        return R.ok();
    }

    /**
     * 分组关联整批保存
     */
    @SaCheckPermission("xk:groupRelation:edit")
    @RepeatSubmit()
    @PostMapping("/groupRelations/{groupId}")
    public R<Void> batchSaveGroupRelations(@PathVariable Long groupId, @RequestBody List<CourseGroupRelation> relations) {
        opsService.batchSaveGroupRelations(groupId, relations);
        return R.ok();
    }

    /**
     * 按工种排教师
     */
    @SaCheckPermission("xk:duties:add")
    @Log(title = "教师安排", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/duties")
    public R<String> saveDuties(@RequestParam Long courseId, @RequestParam Long workTypeId,
                                @RequestParam(defaultValue = "1") String dutyType,
                                @RequestBody List<Long> teacherIds) {
        return R.ok("已安排 " + opsService.saveDuties(courseId, workTypeId, teacherIds, dutyType) + " 名教师");
    }

    /**
     * 学生落到教师名下
     */
    @SaCheckPermission("xk:dutiesStudent:add")
    @Log(title = "学生安排", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/dutiesStudents")
    public R<String> assignStudents(@RequestParam Long courseId, @RequestParam Long workTypeId,
                                    @RequestParam(required = false) Long groupId,
                                    @RequestParam Long teacherId, @RequestBody List<Long> studentIds) {
        return R.ok("已安排 " + opsService.assignStudents(courseId, workTypeId, groupId, teacherId, studentIds) + " 名学生");
    }
}
