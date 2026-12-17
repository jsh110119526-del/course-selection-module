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
import com.course.course.domain.bo.CourseCoefficientBo;
import com.course.course.domain.vo.CourseCoefficientVo;
import com.course.course.service.ICourseCoefficientService;

import java.util.List;

/**
 * 工种系数
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/coefficient")
public class CourseCoefficientController {

    private final ICourseCoefficientService service;

    /**
     * 查询工种系数列表
     */
    @SaCheckPermission("xk:coefficient:list")
    @GetMapping("/list")
    public R<PageResult<CourseCoefficientVo>> list(CourseCoefficientBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询工种系数列表（不分页）
     */
    @SaCheckPermission("xk:coefficient:list")
    @GetMapping("/listAll")
    public R<List<CourseCoefficientVo>> listAll(CourseCoefficientBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取工种系数详情
     */
    @SaCheckPermission("xk:coefficient:query")
    @GetMapping("/{id}")
    public R<CourseCoefficientVo> getInfo(@PathVariable Long id) {
        return R.ok(service.selectById(id));
    }

    /**
     * 新增工种系数
     */
    @SaCheckPermission("xk:coefficient:add")
    @Log(title = "工种系数", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CourseCoefficientBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改工种系数
     */
    @SaCheckPermission("xk:coefficient:edit")
    @Log(title = "工种系数", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CourseCoefficientBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除工种系数
     */
    @SaCheckPermission("xk:coefficient:remove")
    @Log(title = "工种系数", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
