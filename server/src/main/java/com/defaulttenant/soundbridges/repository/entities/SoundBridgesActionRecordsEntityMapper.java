package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesActionRecordsEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SoundBridgesActionRecordsEntity Mapper
*
* @author sys
*/
public interface SoundBridgesActionRecordsEntityMapper extends ReferenceHandleMapper {

    int insert(SoundBridgesActionRecordsEntity bean);

    int batchInsert(List<SoundBridgesActionRecordsEntity> beans);

    int updateBy(SoundBridgesActionRecordsEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SoundBridgesActionRecordsEntity bean);

    int update(SoundBridgesActionRecordsEntity bean, List<String> updateFields);

    int batchUpdate(List<SoundBridgesActionRecordsEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SoundBridgesActionRecordsEntity selectOne(Long id);


    List<SoundBridgesActionRecordsEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}