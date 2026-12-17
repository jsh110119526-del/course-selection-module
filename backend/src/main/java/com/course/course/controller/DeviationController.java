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
import com.course.course.domain.bo.DeviationBo;
import com.course.course.domain.vo.DeviationVo;
import com.course.course.service.IDeviationService;

import java.util.List;

/**
 * 偏差记录
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/deviation")
public class DeviationController {

    private final IDeviationService service;

    /**
     * 查询偏差记录列表
     */
    @SaCheckPermission("xk:deviation:list")
    @GetMapping("/list")
    public R<PageResult<DeviationVo>> list(DeviationBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询偏差记录列表（不分页）
     */
    @SaCheckPermission("xk:deviation:list")
    @GetMapping("/listAll")
    public R<List<DeviationVo>> listAll(DeviationBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取偏差记录详情
     */
    @SaCheckPermission("xk:deviation:query")
    @GetMapping("/{id}")
    public R<DeviationVo> getInfo(@PathVariable Long id) {
        return R.ok(service.selectById(id));
    }

    /**
     * 新增偏差记录
     */
    @SaCheckPermission("xk:deviation:add")
    @Log(title = "偏差记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DeviationBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改偏差记录
     */
    @SaCheckPermission("xk:deviation:edit")
    @Log(title = "偏差记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DeviationBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除偏差记录
     */
    @SaCheckPermission("xk:deviation:remove")
    @Log(title = "偏差记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    /**
     * 导出偏差记录列表
     */
    @SaCheckPermission("xk:deviation:export")
    @Log(title = "偏差记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DeviationBo bo, HttpServletResponse response) {
        List<DeviationVo> list = service.selectList(bo);
        ExcelBuilder.of(list, DeviationVo.class).sheetName("偏差记录").toResponse(response);
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
