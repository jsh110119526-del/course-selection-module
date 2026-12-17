package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.WorkTypeBo;
import com.course.course.domain.vo.WorkTypeVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 工种 服务接口
 *
 * @author xuanke
 */
public interface IWorkTypeService {

    /**
     * 分页查询工种列表
     */
    PageResult<WorkTypeVo> selectPageList(WorkTypeBo bo, PageQuery pageQuery);

    /**
     * 查询工种列表（不分页）
     */
    List<WorkTypeVo> selectList(WorkTypeBo bo);

    /**
     * 查询工种详情
     */
    WorkTypeVo selectById(Long workTypeId);

    /**
     * 新增工种
     */
    Boolean insertByBo(WorkTypeBo bo);

    /**
     * 修改工种
     */
    Boolean updateByBo(WorkTypeBo bo);

    /**
     * 批量删除工种
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
