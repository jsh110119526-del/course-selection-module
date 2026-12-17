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
import com.course.course.domain.FractionDetail;
import com.course.course.service.impl.ScoreOpsService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 成绩业务（录入 / 计算链 / 锁定公布 / 补考导入缓交 / 统计）
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/scoreOps")
public class ScoreOpsController {

    private final ScoreOpsService scoreService;

    /**
     * 教师名下学生（按课程+工种，含已录分数）
     */
    @SaCheckPermission("xk:fractionDetail:list")
    @GetMapping("/teacherStudents")
    public R<List<Map<String, Object>>> teacherStudents(@RequestParam Long courseId, @RequestParam Long workTypeId) {
        return R.ok(scoreService.teacherStudents(courseId, workTypeId));
    }

    /**
     * 批量录入明细分
     */
    @SaCheckPermission("xk:fractionDetail:edit")
    @Log(title = "成绩录入", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/details")
    public R<String> saveDetails(@RequestParam Long courseId, @RequestParam Long workTypeId,
                                 @RequestBody List<FractionDetail> details) {
        return R.ok("已保存 " + scoreService.saveDetails(courseId, workTypeId, details) + " 条明细");
    }

    /**
     * 明细分锁定/解锁
     */
    @SaCheckPermission("xk:fractionDetail:edit")
    @Log(title = "成绩锁定", businessType = BusinessType.UPDATE)
    @PutMapping("/lockDetails")
    public R<String> lockDetails(@RequestParam Long courseId, @RequestParam boolean readonly) {
        return R.ok("已" + (readonly ? "锁定" : "解锁") + " " + scoreService.lockDetails(courseId, readonly) + " 条明细");
    }

    /**
     * 计算汇总（明细分×工种系数 加权）
     */
    @SaCheckPermission("xk:courseScore:edit")
    @Log(title = "成绩计算", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/calc/{courseId}")
    public R<String> calculate(@PathVariable Long courseId) {
        return R.ok("已生成 " + scoreService.calculate(courseId) + " 条汇总成绩");
    }

    /**
     * 标准化系数（课程级批量修正）
     */
    @SaCheckPermission("xk:courseScore:edit")
    @Log(title = "成绩标准化", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/standard")
    public R<String> applyStandard(@RequestParam Long courseId, @RequestParam BigDecimal coefficient) {
        return R.ok("已修正 " + scoreService.applyStandardCoefficient(courseId, coefficient) + " 条成绩");
    }

    /**
     * 修订单人最终成绩
     */
    @SaCheckPermission("xk:courseScore:edit")
    @Log(title = "成绩修订", businessType = BusinessType.UPDATE)
    @PutMapping("/revise")
    public R<Void> revise(@RequestParam Long scoreId, @RequestParam BigDecimal finalFraction) {
        scoreService.reviseFinal(scoreId, finalFraction);
        return R.ok();
    }

    /**
     * 锁定课程成绩
     */
    @SaCheckPermission("xk:courseScore:edit")
    @Log(title = "成绩锁定", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/lock/{courseId}")
    public R<String> lockCourse(@PathVariable Long courseId) {
        return R.ok("已锁定 " + scoreService.lockCourse(courseId) + " 条成绩");
    }

    /**
     * 解锁课程成绩（修订通道）
     */
    @SaCheckPermission("xk:courseScore:edit")
    @Log(title = "成绩解锁", businessType = BusinessType.UPDATE)
    @PostMapping("/unlock/{courseId}")
    public R<String> unlockCourse(@PathVariable Long courseId) {
        return R.ok("已解锁 " + scoreService.unlockCourse(courseId) + " 条成绩");
    }

    /**
     * 公布成绩（学生端可见）
     */
    @SaCheckPermission("xk:courseScore:edit")
    @Log(title = "成绩公布", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/publish/{courseId}")
    public R<String> publish(@PathVariable Long courseId) {
        return R.ok("已公布 " + scoreService.publishCourseScore(courseId) + " 条成绩");
    }

    /**
     * 删除课程成绩（重算通道）
     */
    @SaCheckPermission("xk:courseScore:remove")
    @Log(title = "成绩删除", businessType = BusinessType.DELETE)
    @DeleteMapping("/course/{courseId}")
    public R<String> deleteByCourse(@PathVariable Long courseId) {
        return R.ok("已删除 " + scoreService.deleteByCourse(courseId) + " 条成绩");
    }

    /**
     * 补考成绩录入
     */
    @SaCheckPermission("xk:courseScore:edit")
    @Log(title = "补考管理", businessType = BusinessType.UPDATE)
    @PutMapping("/makeup")
    public R<Void> makeup(@RequestParam Long scoreId, @RequestParam BigDecimal makeupFraction) {
        scoreService.makeup(scoreId, makeupFraction);
        return R.ok();
    }

    /**
     * 缓交标记
     */
    @SaCheckPermission("xk:courseScore:edit")
    @Log(title = "缓交标记", businessType = BusinessType.UPDATE)
    @PutMapping("/delayed")
    public R<Void> delayed(@RequestParam Long scoreId, @RequestParam boolean delayed) {
        scoreService.markDelayed(scoreId, delayed);
        return R.ok();
    }

    /**
     * 期末总评 Excel 导入
     */
    @SaCheckPermission("xk:courseScore:edit")
    @Log(title = "成绩导入", businessType = BusinessType.IMPORT)
    @PostMapping(value = "/importFinal", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public R<String> importFinal(@RequestPart("file") MultipartFile file, @RequestParam Long courseId) throws Exception {
        return R.ok(scoreService.importFinal(file, courseId));
    }

    /**
     * 总评导入模板
     */
    @SaCheckPermission("xk:courseScore:edit")
    @PostMapping("/importFinalTemplate")
    public void importFinalTemplate(jakarta.servlet.http.HttpServletResponse response) {
        com.course.common.excel.utils.ExcelBuilder.of(new ArrayList<ScoreOpsService.FinalImportRow>(),
                ScoreOpsService.FinalImportRow.class).sheetName("期末总评").toResponse(response);
    }

    /**
     * 课程维度统计
     */
    @SaCheckPermission("xk:courseScore:list")
    @GetMapping("/stat/course")
    public R<Map<String, Object>> courseStat(@RequestParam Long courseId) {
        return R.ok(scoreService.courseStat(courseId));
    }

    /**
     * 教师维度统计
     */
    @SaCheckPermission("xk:courseScore:list")
    @GetMapping("/stat/teacher")
    public R<List<Map<String, Object>>> teacherStat(@RequestParam(required = false) Long courseId) {
        return R.ok(scoreService.teacherStat(courseId));
    }
}
