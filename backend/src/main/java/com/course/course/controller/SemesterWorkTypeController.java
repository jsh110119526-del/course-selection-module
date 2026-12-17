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
import com.course.course.domain.bo.SemesterWorkTypeBo;
import com.course.course.domain.vo.SemesterWorkTypeVo;
import com.course.course.service.ISemesterWorkTypeService;

import java.util.List;

/**
 * 学期工种
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/semesterWorkType")
public class SemesterWorkTypeController {

    private final ISemesterWorkTypeService service;

    /**
     * 查询学期工种列表
     */
    @SaCheckPermission("xk:semesterWorkType:list")
    @GetMapping("/list")
    public R<PageResult<SemesterWorkTypeVo>> list(SemesterWorkTypeBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询学期工种列表（不分页）
     */
    @SaCheckPermission("xk:semesterWorkType:list")
    @GetMapping("/listAll")
    public R<List<SemesterWorkTypeVo>> listAll(SemesterWorkTypeBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取学期工种详情
     */
    @SaCheckPermission("xk:semesterWorkType:query")
    @GetMapping("/{id}")
    public R<SemesterWorkTypeVo> getInfo(@PathVariable Long id) {
        return R.ok(service.selectById(id));
    }

    /**
     * 新增学期工种
     */
    @SaCheckPermission("xk:semesterWorkType:add")
    @Log(title = "学期工种", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SemesterWorkTypeBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改学期工种
     */
    @SaCheckPermission("xk:semesterWorkType:edit")
    @Log(title = "学期工种", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SemesterWorkTypeBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除学期工种
     */
    @SaCheckPermission("xk:semesterWorkType:remove")
    @Log(title = "学期工种", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
