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
import com.course.course.domain.bo.CourseCustomerBo;
import com.course.course.domain.vo.CourseCustomerVo;
import com.course.course.service.ICourseCustomerService;

import java.util.List;

/**
 * 选课名单
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/customer")
public class CourseCustomerController {

    private final ICourseCustomerService service;

    /**
     * 查询选课名单列表
     */
    @SaCheckPermission("xk:customer:list")
    @GetMapping("/list")
    public R<PageResult<CourseCustomerVo>> list(CourseCustomerBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询选课名单列表（不分页）
     */
    @SaCheckPermission("xk:customer:list")
    @GetMapping("/listAll")
    public R<List<CourseCustomerVo>> listAll(CourseCustomerBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取选课名单详情
     */
    @SaCheckPermission("xk:customer:query")
    @GetMapping("/{id}")
    public R<CourseCustomerVo> getInfo(@PathVariable Long id) {
        return R.ok(service.selectById(id));
    }

    /**
     * 新增选课名单
     */
    @SaCheckPermission("xk:customer:add")
    @Log(title = "选课名单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CourseCustomerBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改选课名单
     */
    @SaCheckPermission("xk:customer:edit")
    @Log(title = "选课名单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CourseCustomerBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除选课名单
     */
    @SaCheckPermission("xk:customer:remove")
    @Log(title = "选课名单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    /**
     * 导出选课名单列表
     */
    @SaCheckPermission("xk:customer:export")
    @Log(title = "选课名单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CourseCustomerBo bo, HttpServletResponse response) {
        List<CourseCustomerVo> list = service.selectList(bo);
        ExcelBuilder.of(list, CourseCustomerVo.class).sheetName("选课名单").toResponse(response);
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
