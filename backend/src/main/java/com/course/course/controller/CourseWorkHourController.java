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
import com.course.course.domain.bo.CourseWorkHourBo;
import com.course.course.domain.vo.CourseWorkHourVo;
import com.course.course.service.ICourseWorkHourService;

import java.util.List;

/**
 * 类型工时
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/workHour")
public class CourseWorkHourController {

    private final ICourseWorkHourService service;

    /**
     * 查询类型工时列表
     */
    @SaCheckPermission("xk:workHour:list")
    @GetMapping("/list")
    public R<PageResult<CourseWorkHourVo>> list(CourseWorkHourBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询类型工时列表（不分页）
     */
    @SaCheckPermission("xk:workHour:list")
    @GetMapping("/listAll")
    public R<List<CourseWorkHourVo>> listAll(CourseWorkHourBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取类型工时详情
     */
    @SaCheckPermission("xk:workHour:query")
    @GetMapping("/{id}")
    public R<CourseWorkHourVo> getInfo(@PathVariable Long id) {
        return R.ok(service.selectById(id));
    }

    /**
     * 新增类型工时
     */
    @SaCheckPermission("xk:workHour:add")
    @Log(title = "类型工时", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CourseWorkHourBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改类型工时
     */
    @SaCheckPermission("xk:workHour:edit")
    @Log(title = "类型工时", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CourseWorkHourBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除类型工时
     */
    @SaCheckPermission("xk:workHour:remove")
    @Log(title = "类型工时", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
