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
import com.course.common.excel.utils.ExcelBuilder;
import jakarta.servlet.http.HttpServletResponse;
import com.course.course.domain.bo.CourseBo;
import com.course.course.domain.vo.CourseVo;
import com.course.course.service.ICourseService;

import java.util.List;

/**
 * 课程
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/course")
public class CourseController {

    private final ICourseService service;

    /**
     * 查询课程列表
     */
    @SaCheckPermission("xk:course:list")
    @GetMapping("/list")
    public R<PageResult<CourseVo>> list(CourseBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询课程列表（不分页）
     */
    @SaCheckPermission("xk:course:list")
    @GetMapping("/listAll")
    public R<List<CourseVo>> listAll(CourseBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取课程详情
     */
    @SaCheckPermission("xk:course:query")
    @GetMapping("/{courseId}")
    public R<CourseVo> getInfo(@PathVariable Long courseId) {
        return R.ok(service.selectById(courseId));
    }

    /**
     * 新增课程
     */
    @SaCheckPermission("xk:course:add")
    @Log(title = "课程", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CourseBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改课程
     */
    @SaCheckPermission("xk:course:edit")
    @Log(title = "课程", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CourseBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除课程
     */
    @SaCheckPermission("xk:course:remove")
    @Log(title = "课程", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    /**
     * 导出课程列表
     */
    @SaCheckPermission("xk:course:export")
    @Log(title = "课程", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CourseBo bo, HttpServletResponse response) {
        List<CourseVo> list = service.selectList(bo);
        ExcelBuilder.of(list, CourseVo.class).sheetName("课程").toResponse(response);
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
