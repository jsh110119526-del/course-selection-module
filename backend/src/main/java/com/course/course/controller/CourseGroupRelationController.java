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
import com.course.course.domain.bo.CourseGroupRelationBo;
import com.course.course.domain.vo.CourseGroupRelationVo;
import com.course.course.service.ICourseGroupRelationService;

import java.util.List;

/**
 * 分组关联
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/groupRelation")
public class CourseGroupRelationController {

    private final ICourseGroupRelationService service;

    /**
     * 查询分组关联列表
     */
    @SaCheckPermission("xk:groupRelation:list")
    @GetMapping("/list")
    public R<PageResult<CourseGroupRelationVo>> list(CourseGroupRelationBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询分组关联列表（不分页）
     */
    @SaCheckPermission("xk:groupRelation:list")
    @GetMapping("/listAll")
    public R<List<CourseGroupRelationVo>> listAll(CourseGroupRelationBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取分组关联详情
     */
    @SaCheckPermission("xk:groupRelation:query")
    @GetMapping("/{id}")
    public R<CourseGroupRelationVo> getInfo(@PathVariable Long id) {
        return R.ok(service.selectById(id));
    }

    /**
     * 新增分组关联
     */
    @SaCheckPermission("xk:groupRelation:add")
    @Log(title = "分组关联", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CourseGroupRelationBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改分组关联
     */
    @SaCheckPermission("xk:groupRelation:edit")
    @Log(title = "分组关联", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CourseGroupRelationBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除分组关联
     */
    @SaCheckPermission("xk:groupRelation:remove")
    @Log(title = "分组关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
