package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.CourseTypeBo;
import com.course.course.domain.vo.CourseTypeVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 课程类型 服务接口
 *
 * @author xuanke
 */
public interface ICourseTypeService {

    /**
     * 分页查询课程类型列表
     */
    PageResult<CourseTypeVo> selectPageList(CourseTypeBo bo, PageQuery pageQuery);

    /**
     * 查询课程类型列表（不分页）
     */
    List<CourseTypeVo> selectList(CourseTypeBo bo);

    /**
     * 查询课程类型详情
     */
    CourseTypeVo selectById(Long courseTypeId);

    /**
     * 新增课程类型
     */
    Boolean insertByBo(CourseTypeBo bo);

    /**
     * 修改课程类型
     */
    Boolean updateByBo(CourseTypeBo bo);

    /**
     * 批量删除课程类型
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
