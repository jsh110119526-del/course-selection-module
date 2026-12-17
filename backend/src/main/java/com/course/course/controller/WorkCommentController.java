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
import com.course.course.domain.bo.WorkCommentBo;
import com.course.course.domain.vo.WorkCommentVo;
import com.course.course.service.IWorkCommentService;

import java.util.List;

/**
 * 评语词条
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/workComment")
public class WorkCommentController {

    private final IWorkCommentService service;

    /**
     * 查询评语词条列表
     */
    @SaCheckPermission("xk:workComment:list")
    @GetMapping("/list")
    public R<PageResult<WorkCommentVo>> list(WorkCommentBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询评语词条列表（不分页）
     */
    @SaCheckPermission("xk:workComment:list")
    @GetMapping("/listAll")
    public R<List<WorkCommentVo>> listAll(WorkCommentBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取评语词条详情
     */
    @SaCheckPermission("xk:workComment:query")
    @GetMapping("/{id}")
    public R<WorkCommentVo> getInfo(@PathVariable Long id) {
        return R.ok(service.selectById(id));
    }

    /**
     * 新增评语词条
     */
    @SaCheckPermission("xk:workComment:add")
    @Log(title = "评语词条", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody WorkCommentBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改评语词条
     */
    @SaCheckPermission("xk:workComment:edit")
    @Log(title = "评语词条", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody WorkCommentBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除评语词条
     */
    @SaCheckPermission("xk:workComment:remove")
    @Log(title = "评语词条", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
