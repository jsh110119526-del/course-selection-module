package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.CourseDutiesBo;
import com.course.course.domain.vo.CourseDutiesVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 教师安排 服务接口
 *
 * @author xuanke
 */
public interface ICourseDutiesService {

    /**
     * 分页查询教师安排列表
     */
    PageResult<CourseDutiesVo> selectPageList(CourseDutiesBo bo, PageQuery pageQuery);

    /**
     * 查询教师安排列表（不分页）
     */
    List<CourseDutiesVo> selectList(CourseDutiesBo bo);

    /**
     * 查询教师安排详情
     */
    CourseDutiesVo selectById(Long id);

    /**
     * 新增教师安排
     */
    Boolean insertByBo(CourseDutiesBo bo);

    /**
     * 修改教师安排
     */
    Boolean updateByBo(CourseDutiesBo bo);

    /**
     * 批量删除教师安排
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
