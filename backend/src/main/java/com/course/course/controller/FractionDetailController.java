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
import com.course.course.domain.bo.FractionDetailBo;
import com.course.course.domain.vo.FractionDetailVo;
import com.course.course.service.IFractionDetailService;

import java.util.List;

/**
 * 工种明细分
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/fractionDetail")
public class FractionDetailController {

    private final IFractionDetailService service;

    /**
     * 查询工种明细分列表
     */
    @SaCheckPermission("xk:fractionDetail:list")
    @GetMapping("/list")
    public R<PageResult<FractionDetailVo>> list(FractionDetailBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询工种明细分列表（不分页）
     */
    @SaCheckPermission("xk:fractionDetail:list")
    @GetMapping("/listAll")
    public R<List<FractionDetailVo>> listAll(FractionDetailBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取工种明细分详情
     */
    @SaCheckPermission("xk:fractionDetail:query")
    @GetMapping("/{id}")
    public R<FractionDetailVo> getInfo(@PathVariable Long id) {
        return R.ok(service.selectById(id));
    }

    /**
     * 新增工种明细分
     */
    @SaCheckPermission("xk:fractionDetail:add")
    @Log(title = "工种明细分", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody FractionDetailBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改工种明细分
     */
    @SaCheckPermission("xk:fractionDetail:edit")
    @Log(title = "工种明细分", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody FractionDetailBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除工种明细分
     */
    @SaCheckPermission("xk:fractionDetail:remove")
    @Log(title = "工种明细分", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    /**
     * 导出工种明细分列表
     */
    @SaCheckPermission("xk:fractionDetail:export")
    @Log(title = "工种明细分", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(FractionDetailBo bo, HttpServletResponse response) {
        List<FractionDetailVo> list = service.selectList(bo);
        ExcelBuilder.of(list, FractionDetailVo.class).sheetName("工种明细分").toResponse(response);
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
