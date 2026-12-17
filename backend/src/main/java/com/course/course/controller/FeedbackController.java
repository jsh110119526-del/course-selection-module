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
import com.course.course.domain.bo.FeedbackBo;
import com.course.course.domain.vo.FeedbackVo;
import com.course.course.service.IFeedbackService;

import java.util.List;

/**
 * 意见反馈
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/feedback")
public class FeedbackController {

    private final IFeedbackService service;

    /**
     * 查询意见反馈列表
     */
    @SaCheckPermission("xk:feedback:list")
    @GetMapping("/list")
    public R<PageResult<FeedbackVo>> list(FeedbackBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询意见反馈列表（不分页）
     */
    @SaCheckPermission("xk:feedback:list")
    @GetMapping("/listAll")
    public R<List<FeedbackVo>> listAll(FeedbackBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取意见反馈详情
     */
    @SaCheckPermission("xk:feedback:query")
    @GetMapping("/{feedbackId}")
    public R<FeedbackVo> getInfo(@PathVariable Long feedbackId) {
        return R.ok(service.selectById(feedbackId));
    }

    /**
     * 新增意见反馈
     */
    @SaCheckPermission("xk:feedback:add")
    @Log(title = "意见反馈", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody FeedbackBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改意见反馈
     */
    @SaCheckPermission("xk:feedback:edit")
    @Log(title = "意见反馈", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody FeedbackBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除意见反馈
     */
    @SaCheckPermission("xk:feedback:remove")
    @Log(title = "意见反馈", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
