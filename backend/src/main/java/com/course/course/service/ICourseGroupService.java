package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.CourseGroupBo;
import com.course.course.domain.vo.CourseGroupVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 课程分组 服务接口
 *
 * @author xuanke
 */
public interface ICourseGroupService {

    /**
     * 分页查询课程分组列表
     */
    PageResult<CourseGroupVo> selectPageList(CourseGroupBo bo, PageQuery pageQuery);

    /**
     * 查询课程分组列表（不分页）
     */
    List<CourseGroupVo> selectList(CourseGroupBo bo);

    /**
     * 查询课程分组详情
     */
    CourseGroupVo selectById(Long groupId);

    /**
     * 新增课程分组
     */
    Boolean insertByBo(CourseGroupBo bo);

    /**
     * 修改课程分组
     */
    Boolean updateByBo(CourseGroupBo bo);

    /**
     * 批量删除课程分组
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
