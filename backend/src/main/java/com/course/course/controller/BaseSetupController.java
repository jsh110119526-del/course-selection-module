package com.course.course.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.course.common.core.domain.R;
import com.course.common.log.annotation.Log;
import com.course.common.log.enums.BusinessType;
import com.course.common.redis.annotation.RepeatSubmit;
import com.course.course.domain.CourseWorkHour;
import com.course.course.domain.bo.SemesterBo;
import com.course.course.domain.bo.WorkTypeBo;
import com.course.course.domain.vo.SemesterVo;
import com.course.course.domain.vo.WorkTypeVo;
import com.course.course.service.impl.BaseSetupService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 基础设置业务（学期默认/复制、工种树/推送、工时矩阵）
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/base")
public class BaseSetupController {

    private final BaseSetupService baseService;

    /**
     * 设为默认学期
     */
    @SaCheckPermission("xk:semester:edit")
    @Log(title = "学期管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/semester/{semesterId}/default")
    public R<Void> setDefaultSemester(@PathVariable Long semesterId) {
        baseService.setDefault(semesterId);
        return R.ok();
    }

    /**
     * 复制学期工种/工时配置（新学期快速初始化）
     */
    @SaCheckPermission("xk:semester:edit")
    @Log(title = "学期管理", businessType = BusinessType.IMPORT)
    @RepeatSubmit()
    @PostMapping("/semester/copy")
    public R<String> copyConfig(@RequestParam Long fromSemesterId, @RequestParam Long toSemesterId) {
        return R.ok("已复制 " + baseService.copyConfig(fromSemesterId, toSemesterId) + " 项工种配置");
    }

    /**
     * 当前默认学期
     */
    @GetMapping("/semester/default")
    public R<SemesterVo> defaultSemester() {
        return R.ok(baseService.defaultSemester());
    }

    /**
     * 工种树
     */
    @SaCheckPermission("xk:worktype:list")
    @GetMapping("/worktype/tree")
    public R<List<WorkTypeVo>> workTypeTree(WorkTypeBo bo) {
        return R.ok(baseService.workTypeTree(bo));
    }

    /**
     * 工种推送到学期
     */
    @SaCheckPermission("xk:worktype:edit")
    @Log(title = "工种管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/worktype/push")
    public R<String> pushToSemester(@RequestParam Long semesterId, @RequestBody List<Long> workTypeIds) {
        return R.ok("已推送 " + baseService.pushToSemester(semesterId, workTypeIds) + " 个工种");
    }

    /**
     * 工时矩阵查询（学期工种 × 某课程类型）
     */
    @SaCheckPermission("xk:workHour:list")
    @GetMapping("/workHour/matrix")
    public R<Map<String, Object>> workHourMatrix(@RequestParam Long semesterId, @RequestParam Long courseTypeId) {
        return R.ok(baseService.workHourMatrix(semesterId, courseTypeId));
    }

    /**
     * 工时批量保存
     */
    @SaCheckPermission("xk:workHour:edit")
    @Log(title = "工时配置", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/workHour/batch")
    public R<Void> batchSaveWorkHours(@RequestParam Long semesterId, @RequestParam Long courseTypeId,
                                      @RequestBody List<Map<String, Object>> rows) {
        List<CourseWorkHour> hours = rows.stream().map(m -> {
            CourseWorkHour h = new CourseWorkHour();
            h.setWorkTypeId(Long.valueOf(String.valueOf(m.get("workTypeId"))));
            Object v = m.get("workHours");
            h.setWorkHours(v == null || String.valueOf(v).isBlank() ? null : new BigDecimal(String.valueOf(v)));
            return h;
        }).toList();
        baseService.batchSaveWorkHours(semesterId, courseTypeId, hours);
        return R.ok();
    }

}
