package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.CourseScoreBo;
import com.course.course.domain.vo.CourseScoreVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 课程总评 服务接口
 *
 * @author xuanke
 */
public interface ICourseScoreService {

    /**
     * 分页查询课程总评列表
     */
    PageResult<CourseScoreVo> selectPageList(CourseScoreBo bo, PageQuery pageQuery);

    /**
     * 查询课程总评列表（不分页）
     */
    List<CourseScoreVo> selectList(CourseScoreBo bo);

    /**
     * 查询课程总评详情
     */
    CourseScoreVo selectById(Long id);

    /**
     * 新增课程总评
     */
    Boolean insertByBo(CourseScoreBo bo);

    /**
     * 修改课程总评
     */
    Boolean updateByBo(CourseScoreBo bo);

    /**
     * 批量删除课程总评
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
