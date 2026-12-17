package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.DutiesStudentBo;
import com.course.course.domain.vo.DutiesStudentVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 学生安排 服务接口
 *
 * @author xuanke
 */
public interface IDutiesStudentService {

    /**
     * 分页查询学生安排列表
     */
    PageResult<DutiesStudentVo> selectPageList(DutiesStudentBo bo, PageQuery pageQuery);

    /**
     * 查询学生安排列表（不分页）
     */
    List<DutiesStudentVo> selectList(DutiesStudentBo bo);

    /**
     * 查询学生安排详情
     */
    DutiesStudentVo selectById(Long id);

    /**
     * 新增学生安排
     */
    Boolean insertByBo(DutiesStudentBo bo);

    /**
     * 修改学生安排
     */
    Boolean updateByBo(DutiesStudentBo bo);

    /**
     * 批量删除学生安排
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
