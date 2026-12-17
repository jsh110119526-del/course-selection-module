package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.CourseMessageBo;
import com.course.course.domain.vo.CourseMessageVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 定向消息 服务接口
 *
 * @author xuanke
 */
public interface ICourseMessageService {

    /**
     * 分页查询定向消息列表
     */
    PageResult<CourseMessageVo> selectPageList(CourseMessageBo bo, PageQuery pageQuery);

    /**
     * 查询定向消息列表（不分页）
     */
    List<CourseMessageVo> selectList(CourseMessageBo bo);

    /**
     * 查询定向消息详情
     */
    CourseMessageVo selectById(Long messageId);

    /**
     * 新增定向消息
     */
    Boolean insertByBo(CourseMessageBo bo);

    /**
     * 修改定向消息
     */
    Boolean updateByBo(CourseMessageBo bo);

    /**
     * 批量删除定向消息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
