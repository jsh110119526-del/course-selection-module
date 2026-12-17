package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.SemesterWorkTypeBo;
import com.course.course.domain.vo.SemesterWorkTypeVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 学期工种 服务接口
 *
 * @author xuanke
 */
public interface ISemesterWorkTypeService {

    /**
     * 分页查询学期工种列表
     */
    PageResult<SemesterWorkTypeVo> selectPageList(SemesterWorkTypeBo bo, PageQuery pageQuery);

    /**
     * 查询学期工种列表（不分页）
     */
    List<SemesterWorkTypeVo> selectList(SemesterWorkTypeBo bo);

    /**
     * 查询学期工种详情
     */
    SemesterWorkTypeVo selectById(Long id);

    /**
     * 新增学期工种
     */
    Boolean insertByBo(SemesterWorkTypeBo bo);

    /**
     * 修改学期工种
     */
    Boolean updateByBo(SemesterWorkTypeBo bo);

    /**
     * 批量删除学期工种
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
