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
import com.course.course.domain.bo.CourseGroupBo;
import com.course.course.domain.vo.CourseGroupVo;
import com.course.course.service.ICourseGroupService;

import java.util.List;

/**
 * 课程分组
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/group")
public class CourseGroupController {

    private final ICourseGroupService service;

    /**
     * 查询课程分组列表
     */
    @SaCheckPermission("xk:group:list")
    @GetMapping("/list")
    public R<PageResult<CourseGroupVo>> list(CourseGroupBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询课程分组列表（不分页）
     */
    @SaCheckPermission("xk:group:list")
    @GetMapping("/listAll")
    public R<List<CourseGroupVo>> listAll(CourseGroupBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取课程分组详情
     */
    @SaCheckPermission("xk:group:query")
    @GetMapping("/{groupId}")
    public R<CourseGroupVo> getInfo(@PathVariable Long groupId) {
        return R.ok(service.selectById(groupId));
    }

    /**
     * 新增课程分组
     */
    @SaCheckPermission("xk:group:add")
    @Log(title = "课程分组", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CourseGroupBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改课程分组
     */
    @SaCheckPermission("xk:group:edit")
    @Log(title = "课程分组", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CourseGroupBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除课程分组
     */
    @SaCheckPermission("xk:group:remove")
    @Log(title = "课程分组", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
