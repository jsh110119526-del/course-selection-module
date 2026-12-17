package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.CourseLeaveBo;
import com.course.course.domain.vo.CourseLeaveVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 学生请假 服务接口
 *
 * @author xuanke
 */
public interface ICourseLeaveService {

    /**
     * 分页查询学生请假列表
     */
    PageResult<CourseLeaveVo> selectPageList(CourseLeaveBo bo, PageQuery pageQuery);

    /**
     * 查询学生请假列表（不分页）
     */
    List<CourseLeaveVo> selectList(CourseLeaveBo bo);

    /**
     * 查询学生请假详情
     */
    CourseLeaveVo selectById(Long leaveId);

    /**
     * 新增学生请假
     */
    Boolean insertByBo(CourseLeaveBo bo);

    /**
     * 修改学生请假
     */
    Boolean updateByBo(CourseLeaveBo bo);

    /**
     * 批量删除学生请假
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
