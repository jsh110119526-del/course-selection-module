package com.course.course.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.course.common.core.domain.R;
import com.course.common.core.domain.PageResult;
import com.course.common.core.validate.AddGroup;
import com.course.common.core.validate.EditGroup;
import com.course.common.log.annotation.Log;
import com.course.common.log.enums.BusinessType;
import com.course.common.redis.annotation.RepeatSubmit;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.bo.CourseCycleBo;
import com.course.course.domain.vo.CourseCycleVo;
import com.course.course.service.ICourseCycleService;

import java.util.List;

/**
 * 课程周期
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/cycle")
public class CourseCycleController {

    private final ICourseCycleService service;

    /**
     * 查询课程周期列表
     */
    @SaCheckPermission("xk:cycle:list")
    @GetMapping("/list")
    public R<PageResult<CourseCycleVo>> list(CourseCycleBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询课程周期列表（不分页）
     */
    @SaCheckPermission("xk:cycle:list")
    @GetMapping("/listAll")
    public R<List<CourseCycleVo>> listAll(CourseCycleBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取课程周期详情
     */
    @SaCheckPermission("xk:cycle:query")
    @GetMapping("/{cycleId}")
    public R<CourseCycleVo> getInfo(@PathVariable Long cycleId) {
        return R.ok(service.selectById(cycleId));
    }

    /**
     * 新增课程周期
     */
    @SaCheckPermission("xk:cycle:add")
    @Log(title = "课程周期", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CourseCycleBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改课程周期
     */
    @SaCheckPermission("xk:cycle:edit")
    @Log(title = "课程周期", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CourseCycleBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除课程周期
     */
    @SaCheckPermission("xk:cycle:remove")
    @Log(title = "课程周期", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
