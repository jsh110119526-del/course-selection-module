package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.TeacherScoreBo;
import com.course.course.domain.vo.TeacherScoreVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 学生评教 服务接口
 *
 * @author xuanke
 */
public interface ITeacherScoreService {

    /**
     * 分页查询学生评教列表
     */
    PageResult<TeacherScoreVo> selectPageList(TeacherScoreBo bo, PageQuery pageQuery);

    /**
     * 查询学生评教列表（不分页）
     */
    List<TeacherScoreVo> selectList(TeacherScoreBo bo);

    /**
     * 查询学生评教详情
     */
    TeacherScoreVo selectById(Long id);

    /**
     * 新增学生评教
     */
    Boolean insertByBo(TeacherScoreBo bo);

    /**
     * 修改学生评教
     */
    Boolean updateByBo(TeacherScoreBo bo);

    /**
     * 批量删除学生评教
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
