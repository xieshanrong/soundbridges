package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SoundNotificationPersonnelListEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SoundNotificationPersonnelListEntity Mapper
*
* @author sys
*/
public interface SoundNotificationPersonnelListEntityMapper extends ReferenceHandleMapper {

    int insert(SoundNotificationPersonnelListEntity bean);

    int batchInsert(List<SoundNotificationPersonnelListEntity> beans);

    int updateBy(SoundNotificationPersonnelListEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SoundNotificationPersonnelListEntity bean);

    int update(SoundNotificationPersonnelListEntity bean, List<String> updateFields);

    int batchUpdate(List<SoundNotificationPersonnelListEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SoundNotificationPersonnelListEntity selectOne(Long id);


    List<SoundNotificationPersonnelListEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}