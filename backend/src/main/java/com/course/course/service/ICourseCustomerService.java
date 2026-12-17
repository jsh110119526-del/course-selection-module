package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.CourseCustomerBo;
import com.course.course.domain.vo.CourseCustomerVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 选课名单 服务接口
 *
 * @author xuanke
 */
public interface ICourseCustomerService {

    /**
     * 分页查询选课名单列表
     */
    PageResult<CourseCustomerVo> selectPageList(CourseCustomerBo bo, PageQuery pageQuery);

    /**
     * 查询选课名单列表（不分页）
     */
    List<CourseCustomerVo> selectList(CourseCustomerBo bo);

    /**
     * 查询选课名单详情
     */
    CourseCustomerVo selectById(Long id);

    /**
     * 新增选课名单
     */
    Boolean insertByBo(CourseCustomerBo bo);

    /**
     * 修改选课名单
     */
    Boolean updateByBo(CourseCustomerBo bo);

    /**
     * 批量删除选课名单
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
