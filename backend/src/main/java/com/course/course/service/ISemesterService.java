package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.SemesterBo;
import com.course.course.domain.vo.SemesterVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 学期 服务接口
 *
 * @author xuanke
 */
public interface ISemesterService {

    /**
     * 分页查询学期列表
     */
    PageResult<SemesterVo> selectPageList(SemesterBo bo, PageQuery pageQuery);

    /**
     * 查询学期列表（不分页）
     */
    List<SemesterVo> selectList(SemesterBo bo);

    /**
     * 查询学期详情
     */
    SemesterVo selectById(Long semesterId);

    /**
     * 新增学期
     */
    Boolean insertByBo(SemesterBo bo);

    /**
     * 修改学期
     */
    Boolean updateByBo(SemesterBo bo);

    /**
     * 批量删除学期
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
