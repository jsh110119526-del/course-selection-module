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
import com.course.course.domain.bo.CourseTypeBo;
import com.course.course.domain.vo.CourseTypeVo;
import com.course.course.service.ICourseTypeService;

import java.util.List;

/**
 * 课程类型
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/coursetype")
public class CourseTypeController {

    private final ICourseTypeService service;

    /**
     * 查询课程类型列表
     */
    @SaCheckPermission("xk:coursetype:list")
    @GetMapping("/list")
    public R<PageResult<CourseTypeVo>> list(CourseTypeBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询课程类型列表（不分页）
     */
    @SaCheckPermission("xk:coursetype:list")
    @GetMapping("/listAll")
    public R<List<CourseTypeVo>> listAll(CourseTypeBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取课程类型详情
     */
    @SaCheckPermission("xk:coursetype:query")
    @GetMapping("/{courseTypeId}")
    public R<CourseTypeVo> getInfo(@PathVariable Long courseTypeId) {
        return R.ok(service.selectById(courseTypeId));
    }

    /**
     * 新增课程类型
     */
    @SaCheckPermission("xk:coursetype:add")
    @Log(title = "课程类型", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CourseTypeBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改课程类型
     */
    @SaCheckPermission("xk:coursetype:edit")
    @Log(title = "课程类型", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CourseTypeBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除课程类型
     */
    @SaCheckPermission("xk:coursetype:remove")
    @Log(title = "课程类型", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    /**
     * 导出课程类型列表
     */
    @SaCheckPermission("xk:coursetype:export")
    @Log(title = "课程类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CourseTypeBo bo, HttpServletResponse response) {
        List<CourseTypeVo> list = service.selectList(bo);
        ExcelBuilder.of(list, CourseTypeVo.class).sheetName("课程类型").toResponse(response);
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
