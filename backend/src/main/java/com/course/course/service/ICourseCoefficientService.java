package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.CourseCoefficientBo;
import com.course.course.domain.vo.CourseCoefficientVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 工种系数 服务接口
 *
 * @author xuanke
 */
public interface ICourseCoefficientService {

    /**
     * 分页查询工种系数列表
     */
    PageResult<CourseCoefficientVo> selectPageList(CourseCoefficientBo bo, PageQuery pageQuery);

    /**
     * 查询工种系数列表（不分页）
     */
    List<CourseCoefficientVo> selectList(CourseCoefficientBo bo);

    /**
     * 查询工种系数详情
     */
    CourseCoefficientVo selectById(Long id);

    /**
     * 新增工种系数
     */
    Boolean insertByBo(CourseCoefficientBo bo);

    /**
     * 修改工种系数
     */
    Boolean updateByBo(CourseCoefficientBo bo);

    /**
     * 批量删除工种系数
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
