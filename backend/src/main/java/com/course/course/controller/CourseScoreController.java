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
import com.course.course.domain.bo.CourseScoreBo;
import com.course.course.domain.vo.CourseScoreVo;
import com.course.course.service.ICourseScoreService;

import java.util.List;

/**
 * 课程总评
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/courseScore")
public class CourseScoreController {

    private final ICourseScoreService service;

    /**
     * 查询课程总评列表
     */
    @SaCheckPermission("xk:courseScore:list")
    @GetMapping("/list")
    public R<PageResult<CourseScoreVo>> list(CourseScoreBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询课程总评列表（不分页）
     */
    @SaCheckPermission("xk:courseScore:list")
    @GetMapping("/listAll")
    public R<List<CourseScoreVo>> listAll(CourseScoreBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取课程总评详情
     */
    @SaCheckPermission("xk:courseScore:query")
    @GetMapping("/{id}")
    public R<CourseScoreVo> getInfo(@PathVariable Long id) {
        return R.ok(service.selectById(id));
    }

    /**
     * 新增课程总评
     */
    @SaCheckPermission("xk:courseScore:add")
    @Log(title = "课程总评", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CourseScoreBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改课程总评
     */
    @SaCheckPermission("xk:courseScore:edit")
    @Log(title = "课程总评", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CourseScoreBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除课程总评
     */
    @SaCheckPermission("xk:courseScore:remove")
    @Log(title = "课程总评", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    /**
     * 导出课程总评列表
     */
    @SaCheckPermission("xk:courseScore:export")
    @Log(title = "课程总评", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CourseScoreBo bo, HttpServletResponse response) {
        List<CourseScoreVo> list = service.selectList(bo);
        ExcelBuilder.of(list, CourseScoreVo.class).sheetName("课程总评").toResponse(response);
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
