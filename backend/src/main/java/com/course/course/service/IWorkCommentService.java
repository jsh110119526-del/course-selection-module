package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.WorkCommentBo;
import com.course.course.domain.vo.WorkCommentVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 评语词条 服务接口
 *
 * @author xuanke
 */
public interface IWorkCommentService {

    /**
     * 分页查询评语词条列表
     */
    PageResult<WorkCommentVo> selectPageList(WorkCommentBo bo, PageQuery pageQuery);

    /**
     * 查询评语词条列表（不分页）
     */
    List<WorkCommentVo> selectList(WorkCommentBo bo);

    /**
     * 查询评语词条详情
     */
    WorkCommentVo selectById(Long id);

    /**
     * 新增评语词条
     */
    Boolean insertByBo(WorkCommentBo bo);

    /**
     * 修改评语词条
     */
    Boolean updateByBo(WorkCommentBo bo);

    /**
     * 批量删除评语词条
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
