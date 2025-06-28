package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsSettingEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate VideoBusinessCardsSettingEntity Mapper
*
* @author sys
*/
public interface VideoBusinessCardsSettingEntityMapper extends ReferenceHandleMapper {

    int insert(VideoBusinessCardsSettingEntity bean);

    int batchInsert(List<VideoBusinessCardsSettingEntity> beans);

    int updateBy(VideoBusinessCardsSettingEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(VideoBusinessCardsSettingEntity bean);

    int update(VideoBusinessCardsSettingEntity bean, List<String> updateFields);

    int batchUpdate(List<VideoBusinessCardsSettingEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    VideoBusinessCardsSettingEntity selectOne(Long id);


    List<VideoBusinessCardsSettingEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}