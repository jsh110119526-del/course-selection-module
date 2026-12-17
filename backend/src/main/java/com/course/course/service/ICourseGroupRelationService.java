package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.CourseGroupRelationBo;
import com.course.course.domain.vo.CourseGroupRelationVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 分组关联 服务接口
 *
 * @author xuanke
 */
public interface ICourseGroupRelationService {

    /**
     * 分页查询分组关联列表
     */
    PageResult<CourseGroupRelationVo> selectPageList(CourseGroupRelationBo bo, PageQuery pageQuery);

    /**
     * 查询分组关联列表（不分页）
     */
    List<CourseGroupRelationVo> selectList(CourseGroupRelationBo bo);

    /**
     * 查询分组关联详情
     */
    CourseGroupRelationVo selectById(Long id);

    /**
     * 新增分组关联
     */
    Boolean insertByBo(CourseGroupRelationBo bo);

    /**
     * 修改分组关联
     */
    Boolean updateByBo(CourseGroupRelationBo bo);

    /**
     * 批量删除分组关联
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
