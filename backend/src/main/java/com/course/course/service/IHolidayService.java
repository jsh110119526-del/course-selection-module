package com.course.course.service;

import com.course.common.core.domain.PageResult;
import com.course.course.domain.bo.HolidayBo;
import com.course.course.domain.vo.HolidayVo;
import com.course.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 学期假期 服务接口
 *
 * @author xuanke
 */
public interface IHolidayService {

    /**
     * 分页查询学期假期列表
     */
    PageResult<HolidayVo> selectPageList(HolidayBo bo, PageQuery pageQuery);

    /**
     * 查询学期假期列表（不分页）
     */
    List<HolidayVo> selectList(HolidayBo bo);

    /**
     * 查询学期假期详情
     */
    HolidayVo selectById(Long holidayId);

    /**
     * 新增学期假期
     */
    Boolean insertByBo(HolidayBo bo);

    /**
     * 修改学期假期
     */
    Boolean updateByBo(HolidayBo bo);

    /**
     * 批量删除学期假期
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);
}
