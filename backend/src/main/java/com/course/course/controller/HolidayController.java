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
import com.course.course.domain.bo.HolidayBo;
import com.course.course.domain.vo.HolidayVo;
import com.course.course.service.IHolidayService;

import java.util.List;

/**
 * 学期假期
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/holiday")
public class HolidayController {

    private final IHolidayService service;

    /**
     * 查询学期假期列表
     */
    @SaCheckPermission("xk:holiday:list")
    @GetMapping("/list")
    public R<PageResult<HolidayVo>> list(HolidayBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询学期假期列表（不分页）
     */
    @SaCheckPermission("xk:holiday:list")
    @GetMapping("/listAll")
    public R<List<HolidayVo>> listAll(HolidayBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取学期假期详情
     */
    @SaCheckPermission("xk:holiday:query")
    @GetMapping("/{holidayId}")
    public R<HolidayVo> getInfo(@PathVariable Long holidayId) {
        return R.ok(service.selectById(holidayId));
    }

    /**
     * 新增学期假期
     */
    @SaCheckPermission("xk:holiday:add")
    @Log(title = "学期假期", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HolidayBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改学期假期
     */
    @SaCheckPermission("xk:holiday:edit")
    @Log(title = "学期假期", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HolidayBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除学期假期
     */
    @SaCheckPermission("xk:holiday:remove")
    @Log(title = "学期假期", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    /**
     * 导出学期假期列表
     */
    @SaCheckPermission("xk:holiday:export")
    @Log(title = "学期假期", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HolidayBo bo, HttpServletResponse response) {
        List<HolidayVo> list = service.selectList(bo);
        ExcelBuilder.of(list, HolidayVo.class).sheetName("学期假期").toResponse(response);
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
