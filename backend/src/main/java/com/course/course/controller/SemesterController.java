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
import com.course.course.domain.bo.SemesterBo;
import com.course.course.domain.vo.SemesterVo;
import com.course.course.service.ISemesterService;

import java.util.List;

/**
 * 学期
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/semester")
public class SemesterController {

    private final ISemesterService service;

    /**
     * 查询学期列表
     */
    @SaCheckPermission("xk:semester:list")
    @GetMapping("/list")
    public R<PageResult<SemesterVo>> list(SemesterBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询学期列表（不分页）
     */
    @SaCheckPermission("xk:semester:list")
    @GetMapping("/listAll")
    public R<List<SemesterVo>> listAll(SemesterBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取学期详情
     */
    @SaCheckPermission("xk:semester:query")
    @GetMapping("/{semesterId}")
    public R<SemesterVo> getInfo(@PathVariable Long semesterId) {
        return R.ok(service.selectById(semesterId));
    }

    /**
     * 新增学期
     */
    @SaCheckPermission("xk:semester:add")
    @Log(title = "学期", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SemesterBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改学期
     */
    @SaCheckPermission("xk:semester:edit")
    @Log(title = "学期", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SemesterBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除学期
     */
    @SaCheckPermission("xk:semester:remove")
    @Log(title = "学期", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    /**
     * 导出学期列表
     */
    @SaCheckPermission("xk:semester:export")
    @Log(title = "学期", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SemesterBo bo, HttpServletResponse response) {
        List<SemesterVo> list = service.selectList(bo);
        ExcelBuilder.of(list, SemesterVo.class).sheetName("学期").toResponse(response);
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
