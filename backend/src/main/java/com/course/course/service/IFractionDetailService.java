package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.FractionDetailBo;
import com.course.course.domain.vo.FractionDetailVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 工种明细分 服务接口
 *
 * @author xuanke
 */
public interface IFractionDetailService {

    /**
     * 分页查询工种明细分列表
     */
    PageResult<FractionDetailVo> selectPageList(FractionDetailBo bo, PageQuery pageQuery);

    /**
     * 查询工种明细分列表（不分页）
     */
    List<FractionDetailVo> selectList(FractionDetailBo bo);

    /**
     * 查询工种明细分详情
     */
    FractionDetailVo selectById(Long id);

    /**
     * 新增工种明细分
     */
    Boolean insertByBo(FractionDetailBo bo);

    /**
     * 修改工种明细分
     */
    Boolean updateByBo(FractionDetailBo bo);

    /**
     * 批量删除工种明细分
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
