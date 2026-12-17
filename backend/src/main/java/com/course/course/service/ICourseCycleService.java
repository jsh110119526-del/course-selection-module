package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.CourseCycleBo;
import com.course.course.domain.vo.CourseCycleVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 课程周期 服务接口
 *
 * @author xuanke
 */
public interface ICourseCycleService {

    /**
     * 分页查询课程周期列表
     */
    PageResult<CourseCycleVo> selectPageList(CourseCycleBo bo, PageQuery pageQuery);

    /**
     * 查询课程周期列表（不分页）
     */
    List<CourseCycleVo> selectList(CourseCycleBo bo);

    /**
     * 查询课程周期详情
     */
    CourseCycleVo selectById(Long cycleId);

    /**
     * 新增课程周期
     */
    Boolean insertByBo(CourseCycleBo bo);

    /**
     * 修改课程周期
     */
    Boolean updateByBo(CourseCycleBo bo);

    /**
     * 批量删除课程周期
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
