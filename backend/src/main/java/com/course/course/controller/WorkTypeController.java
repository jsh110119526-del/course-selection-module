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
import com.course.course.domain.bo.WorkTypeBo;
import com.course.course.domain.vo.WorkTypeVo;
import com.course.course.service.IWorkTypeService;

import java.util.List;

/**
 * 工种
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/worktype")
public class WorkTypeController {

    private final IWorkTypeService service;

    /**
     * 查询工种列表
     */
    @SaCheckPermission("xk:worktype:list")
    @GetMapping("/list")
    public R<PageResult<WorkTypeVo>> list(WorkTypeBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询工种列表（不分页）
     */
    @SaCheckPermission("xk:worktype:list")
    @GetMapping("/listAll")
    public R<List<WorkTypeVo>> listAll(WorkTypeBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取工种详情
     */
    @SaCheckPermission("xk:worktype:query")
    @GetMapping("/{workTypeId}")
    public R<WorkTypeVo> getInfo(@PathVariable Long workTypeId) {
        return R.ok(service.selectById(workTypeId));
    }

    /**
     * 新增工种
     */
    @SaCheckPermission("xk:worktype:add")
    @Log(title = "工种", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody WorkTypeBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改工种
     */
    @SaCheckPermission("xk:worktype:edit")
    @Log(title = "工种", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody WorkTypeBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除工种
     */
    @SaCheckPermission("xk:worktype:remove")
    @Log(title = "工种", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    /**
     * 导出工种列表
     */
    @SaCheckPermission("xk:worktype:export")
    @Log(title = "工种", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(WorkTypeBo bo, HttpServletResponse response) {
        List<WorkTypeVo> list = service.selectList(bo);
        ExcelBuilder.of(list, WorkTypeVo.class).sheetName("工种").toResponse(response);
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
