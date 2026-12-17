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
import com.course.course.domain.bo.DutiesStudentBo;
import com.course.course.domain.vo.DutiesStudentVo;
import com.course.course.service.IDutiesStudentService;

import java.util.List;

/**
 * 学生安排
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/dutiesStudent")
public class DutiesStudentController {

    private final IDutiesStudentService service;

    /**
     * 查询学生安排列表
     */
    @SaCheckPermission("xk:dutiesStudent:list")
    @GetMapping("/list")
    public R<PageResult<DutiesStudentVo>> list(DutiesStudentBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询学生安排列表（不分页）
     */
    @SaCheckPermission("xk:dutiesStudent:list")
    @GetMapping("/listAll")
    public R<List<DutiesStudentVo>> listAll(DutiesStudentBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取学生安排详情
     */
    @SaCheckPermission("xk:dutiesStudent:query")
    @GetMapping("/{id}")
    public R<DutiesStudentVo> getInfo(@PathVariable Long id) {
        return R.ok(service.selectById(id));
    }

    /**
     * 新增学生安排
     */
    @SaCheckPermission("xk:dutiesStudent:add")
    @Log(title = "学生安排", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DutiesStudentBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改学生安排
     */
    @SaCheckPermission("xk:dutiesStudent:edit")
    @Log(title = "学生安排", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DutiesStudentBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除学生安排
     */
    @SaCheckPermission("xk:dutiesStudent:remove")
    @Log(title = "学生安排", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    /**
     * 导出学生安排列表
     */
    @SaCheckPermission("xk:dutiesStudent:export")
    @Log(title = "学生安排", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DutiesStudentBo bo, HttpServletResponse response) {
        List<DutiesStudentVo> list = service.selectList(bo);
        ExcelBuilder.of(list, DutiesStudentVo.class).sheetName("学生安排").toResponse(response);
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
