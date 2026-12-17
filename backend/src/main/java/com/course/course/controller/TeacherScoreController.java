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
import com.course.course.domain.bo.TeacherScoreBo;
import com.course.course.domain.vo.TeacherScoreVo;
import com.course.course.service.ITeacherScoreService;

import java.util.List;

/**
 * 学生评教
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/teacherScore")
public class TeacherScoreController {

    private final ITeacherScoreService service;

    /**
     * 查询学生评教列表
     */
    @SaCheckPermission("xk:teacherScore:list")
    @GetMapping("/list")
    public R<PageResult<TeacherScoreVo>> list(TeacherScoreBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询学生评教列表（不分页）
     */
    @SaCheckPermission("xk:teacherScore:list")
    @GetMapping("/listAll")
    public R<List<TeacherScoreVo>> listAll(TeacherScoreBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取学生评教详情
     */
    @SaCheckPermission("xk:teacherScore:query")
    @GetMapping("/{id}")
    public R<TeacherScoreVo> getInfo(@PathVariable Long id) {
        return R.ok(service.selectById(id));
    }

    /**
     * 新增学生评教
     */
    @SaCheckPermission("xk:teacherScore:add")
    @Log(title = "学生评教", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TeacherScoreBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改学生评教
     */
    @SaCheckPermission("xk:teacherScore:edit")
    @Log(title = "学生评教", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TeacherScoreBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除学生评教
     */
    @SaCheckPermission("xk:teacherScore:remove")
    @Log(title = "学生评教", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    /**
     * 导出学生评教列表
     */
    @SaCheckPermission("xk:teacherScore:export")
    @Log(title = "学生评教", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TeacherScoreBo bo, HttpServletResponse response) {
        List<TeacherScoreVo> list = service.selectList(bo);
        ExcelBuilder.of(list, TeacherScoreVo.class).sheetName("学生评教").toResponse(response);
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
