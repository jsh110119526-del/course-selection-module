package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.CourseCustomer;
import com.course.course.domain.bo.CourseCustomerBo;
import com.course.course.domain.vo.CourseCustomerVo;
import com.course.course.mapper.CourseCustomerMapper;
import com.course.course.service.ICourseCustomerService;

import java.util.Collection;
import java.util.List;

/**
 * 选课名单 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class CourseCustomerServiceImpl implements ICourseCustomerService {

    private final CourseCustomerMapper baseMapper;

    @Override
    public PageResult<CourseCustomerVo> selectPageList(CourseCustomerBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CourseCustomer> lqw = buildQueryWrapper(bo);
        Page<CourseCustomerVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<CourseCustomerVo> selectList(CourseCustomerBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public CourseCustomerVo selectById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public Boolean insertByBo(CourseCustomerBo bo) {
        CourseCustomer add = MapstructUtils.convert(bo, CourseCustomer.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CourseCustomerBo bo) {
        CourseCustomer update = MapstructUtils.convert(bo, CourseCustomer.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<CourseCustomer> buildQueryWrapper(CourseCustomerBo bo) {
        LambdaQueryWrapper<CourseCustomer> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getCourseId() != null, CourseCustomer::getCourseId, bo.getCourseId());
        lqw.eq(bo.getCycleId() != null, CourseCustomer::getCycleId, bo.getCycleId());
        lqw.eq(bo.getGroupId() != null, CourseCustomer::getGroupId, bo.getGroupId());
        lqw.eq(bo.getUserId() != null, CourseCustomer::getUserId, bo.getUserId());
        lqw.like(StringUtils.isNotBlank(bo.getStudentNo()), CourseCustomer::getStudentNo, bo.getStudentNo());
        lqw.like(StringUtils.isNotBlank(bo.getStudentName()), CourseCustomer::getStudentName, bo.getStudentName());
        lqw.eq(StringUtils.isNotBlank(bo.getSource()), CourseCustomer::getSource, bo.getSource());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), CourseCustomer::getStatus, bo.getStatus());
                lqw.orderByDesc(CourseCustomer::getId);
        return lqw;
    }
}
