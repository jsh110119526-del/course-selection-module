package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.DeviationBo;
import com.course.course.domain.vo.DeviationVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 偏差记录 服务接口
 *
 * @author xuanke
 */
public interface IDeviationService {

    /**
     * 分页查询偏差记录列表
     */
    PageResult<DeviationVo> selectPageList(DeviationBo bo, PageQuery pageQuery);

    /**
     * 查询偏差记录列表（不分页）
     */
    List<DeviationVo> selectList(DeviationBo bo);

    /**
     * 查询偏差记录详情
     */
    DeviationVo selectById(Long id);

    /**
     * 新增偏差记录
     */
    Boolean insertByBo(DeviationBo bo);

    /**
     * 修改偏差记录
     */
    Boolean updateByBo(DeviationBo bo);

    /**
     * 批量删除偏差记录
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
