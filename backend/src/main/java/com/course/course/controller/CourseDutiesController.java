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
import com.course.course.domain.bo.CourseDutiesBo;
import com.course.course.domain.vo.CourseDutiesVo;
import com.course.course.service.ICourseDutiesService;

import java.util.List;

/**
 * 教师安排
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/duties")
public class CourseDutiesController {

    private final ICourseDutiesService service;

    /**
     * 查询教师安排列表
     */
    @SaCheckPermission("xk:duties:list")
    @GetMapping("/list")
    public R<PageResult<CourseDutiesVo>> list(CourseDutiesBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询教师安排列表（不分页）
     */
    @SaCheckPermission("xk:duties:list")
    @GetMapping("/listAll")
    public R<List<CourseDutiesVo>> listAll(CourseDutiesBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取教师安排详情
     */
    @SaCheckPermission("xk:duties:query")
    @GetMapping("/{id}")
    public R<CourseDutiesVo> getInfo(@PathVariable Long id) {
        return R.ok(service.selectById(id));
    }

    /**
     * 新增教师安排
     */
    @SaCheckPermission("xk:duties:add")
    @Log(title = "教师安排", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CourseDutiesBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改教师安排
     */
    @SaCheckPermission("xk:duties:edit")
    @Log(title = "教师安排", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CourseDutiesBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除教师安排
     */
    @SaCheckPermission("xk:duties:remove")
    @Log(title = "教师安排", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    /**
     * 导出教师安排列表
     */
    @SaCheckPermission("xk:duties:export")
    @Log(title = "教师安排", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CourseDutiesBo bo, HttpServletResponse response) {
        List<CourseDutiesVo> list = service.selectList(bo);
        ExcelBuilder.of(list, CourseDutiesVo.class).sheetName("教师安排").toResponse(response);
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
