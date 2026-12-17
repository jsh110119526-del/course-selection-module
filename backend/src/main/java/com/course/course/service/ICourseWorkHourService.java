package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.CourseWorkHourBo;
import com.course.course.domain.vo.CourseWorkHourVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 类型工时 服务接口
 *
 * @author xuanke
 */
public interface ICourseWorkHourService {

    /**
     * 分页查询类型工时列表
     */
    PageResult<CourseWorkHourVo> selectPageList(CourseWorkHourBo bo, PageQuery pageQuery);

    /**
     * 查询类型工时列表（不分页）
     */
    List<CourseWorkHourVo> selectList(CourseWorkHourBo bo);

    /**
     * 查询类型工时详情
     */
    CourseWorkHourVo selectById(Long id);

    /**
     * 新增类型工时
     */
    Boolean insertByBo(CourseWorkHourBo bo);

    /**
     * 修改类型工时
     */
    Boolean updateByBo(CourseWorkHourBo bo);

    /**
     * 批量删除类型工时
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
