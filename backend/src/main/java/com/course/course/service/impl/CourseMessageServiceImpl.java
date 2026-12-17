package com.course.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.course.common.core.domain.PageResult;
import com.course.common.core.utils.MapstructUtils;
import com.course.common.core.utils.StringUtils;
import com.course.common.mybatis.core.page.PageQuery;
import com.course.course.domain.CourseMessage;
import com.course.course.domain.bo.CourseMessageBo;
import com.course.course.domain.vo.CourseMessageVo;
import com.course.course.mapper.CourseMessageMapper;
import com.course.course.service.ICourseMessageService;

import java.util.Collection;
import java.util.List;

/**
 * 定向消息 服务层实现
 *
 * @author xuanke
 */
@RequiredArgsConstructor
@Service
public class CourseMessageServiceImpl implements ICourseMessageService {

    private final CourseMessageMapper baseMapper;

    @Override
    public PageResult<CourseMessageVo> selectPageList(CourseMessageBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CourseMessage> lqw = buildQueryWrapper(bo);
        Page<CourseMessageVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return PageResult.build(page.getRecords(), page.getTotal());
    }

    @Override
    public List<CourseMessageVo> selectList(CourseMessageBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    @Override
    public CourseMessageVo selectById(Long messageId) {
        return baseMapper.selectVoById(messageId);
    }

    @Override
    public Boolean insertByBo(CourseMessageBo bo) {
        CourseMessage add = MapstructUtils.convert(bo, CourseMessage.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setMessageId(add.getMessageId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CourseMessageBo bo) {
        CourseMessage update = MapstructUtils.convert(bo, CourseMessage.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<CourseMessage> buildQueryWrapper(CourseMessageBo bo) {
        LambdaQueryWrapper<CourseMessage> lqw = new LambdaQueryWrapper<>();
        lqw.eq(StringUtils.isNotBlank(bo.getObjType()), CourseMessage::getObjType, bo.getObjType());
        lqw.like(StringUtils.isNotBlank(bo.getTitle()), CourseMessage::getTitle, bo.getTitle());
                lqw.orderByDesc(CourseMessage::getMessageId);
        return lqw;
    }
}
