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
import com.course.course.domain.bo.CourseMessageBo;
import com.course.course.domain.vo.CourseMessageVo;
import com.course.course.service.ICourseMessageService;

import java.util.List;

/**
 * 定向消息
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/message")
public class CourseMessageController {

    private final ICourseMessageService service;

    /**
     * 查询定向消息列表
     */
    @SaCheckPermission("xk:message:list")
    @GetMapping("/list")
    public R<PageResult<CourseMessageVo>> list(CourseMessageBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询定向消息列表（不分页）
     */
    @SaCheckPermission("xk:message:list")
    @GetMapping("/listAll")
    public R<List<CourseMessageVo>> listAll(CourseMessageBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取定向消息详情
     */
    @SaCheckPermission("xk:message:query")
    @GetMapping("/{messageId}")
    public R<CourseMessageVo> getInfo(@PathVariable Long messageId) {
        return R.ok(service.selectById(messageId));
    }

    /**
     * 新增定向消息
     */
    @SaCheckPermission("xk:message:add")
    @Log(title = "定向消息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CourseMessageBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改定向消息
     */
    @SaCheckPermission("xk:message:edit")
    @Log(title = "定向消息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CourseMessageBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除定向消息
     */
    @SaCheckPermission("xk:message:remove")
    @Log(title = "定向消息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
