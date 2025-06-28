package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsConfigEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate VideoBusinessCardsConfigEntity Mapper
*
* @author sys
*/
public interface VideoBusinessCardsConfigEntityMapper extends ReferenceHandleMapper {

    int insert(VideoBusinessCardsConfigEntity bean);

    int batchInsert(List<VideoBusinessCardsConfigEntity> beans);

    int updateBy(VideoBusinessCardsConfigEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(VideoBusinessCardsConfigEntity bean);

    int update(VideoBusinessCardsConfigEntity bean, List<String> updateFields);

    int batchUpdate(List<VideoBusinessCardsConfigEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    VideoBusinessCardsConfigEntity selectOne(Long id);


    List<VideoBusinessCardsConfigEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}