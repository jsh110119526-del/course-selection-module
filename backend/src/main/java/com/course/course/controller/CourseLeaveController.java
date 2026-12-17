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
import com.course.course.domain.bo.CourseLeaveBo;
import com.course.course.domain.vo.CourseLeaveVo;
import com.course.course.service.ICourseLeaveService;

import java.util.List;

/**
 * 学生请假
 *
 * @author xuanke
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/xk/leave")
public class CourseLeaveController {

    private final ICourseLeaveService service;

    /**
     * 查询学生请假列表
     */
    @SaCheckPermission("xk:leave:list")
    @GetMapping("/list")
    public R<PageResult<CourseLeaveVo>> list(CourseLeaveBo bo, PageQuery pageQuery) {
        return R.ok(service.selectPageList(bo, pageQuery));
    }

    /**
     * 查询学生请假列表（不分页）
     */
    @SaCheckPermission("xk:leave:list")
    @GetMapping("/listAll")
    public R<List<CourseLeaveVo>> listAll(CourseLeaveBo bo) {
        return R.ok(service.selectList(bo));
    }

    /**
     * 获取学生请假详情
     */
    @SaCheckPermission("xk:leave:query")
    @GetMapping("/{leaveId}")
    public R<CourseLeaveVo> getInfo(@PathVariable Long leaveId) {
        return R.ok(service.selectById(leaveId));
    }

    /**
     * 新增学生请假
     */
    @SaCheckPermission("xk:leave:add")
    @Log(title = "学生请假", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CourseLeaveBo bo) {
        return toAjax(service.insertByBo(bo));
    }

    /**
     * 修改学生请假
     */
    @SaCheckPermission("xk:leave:edit")
    @Log(title = "学生请假", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CourseLeaveBo bo) {
        return toAjax(service.updateByBo(bo));
    }

    /**
     * 删除学生请假
     */
    @SaCheckPermission("xk:leave:remove")
    @Log(title = "学生请假", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(service.deleteWithValidByIds(List.of(ids)));
    }

    /**
     * 导出学生请假列表
     */
    @SaCheckPermission("xk:leave:export")
    @Log(title = "学生请假", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CourseLeaveBo bo, HttpServletResponse response) {
        List<CourseLeaveVo> list = service.selectList(bo);
        ExcelBuilder.of(list, CourseLeaveVo.class).sheetName("学生请假").toResponse(response);
    }

    private R<Void> toAjax(boolean flag) {
        return flag ? R.ok() : R.fail();
    }
}
