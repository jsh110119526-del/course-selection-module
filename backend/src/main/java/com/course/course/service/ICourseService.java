package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.CourseBo;
import com.course.course.domain.vo.CourseVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 课程 服务接口
 *
 * @author xuanke
 */
public interface ICourseService {

    /**
     * 分页查询课程列表
     */
    PageResult<CourseVo> selectPageList(CourseBo bo, PageQuery pageQuery);

    /**
     * 查询课程列表（不分页）
     */
    List<CourseVo> selectList(CourseBo bo);

    /**
     * 查询课程详情
     */
    CourseVo selectById(Long courseId);

    /**
     * 新增课程
     */
    Boolean insertByBo(CourseBo bo);

    /**
     * 修改课程
     */
    Boolean updateByBo(CourseBo bo);

    /**
     * 批量删除课程
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
