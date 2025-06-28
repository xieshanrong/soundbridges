package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesLoginlogEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SoundBridgesLoginlogEntity Mapper
*
* @author sys
*/
public interface SoundBridgesLoginlogEntityMapper extends ReferenceHandleMapper {

    int insert(SoundBridgesLoginlogEntity bean);

    int batchInsert(List<SoundBridgesLoginlogEntity> beans);

    int updateBy(SoundBridgesLoginlogEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SoundBridgesLoginlogEntity bean);

    int update(SoundBridgesLoginlogEntity bean, List<String> updateFields);

    int batchUpdate(List<SoundBridgesLoginlogEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SoundBridgesLoginlogEntity selectOne(Long id);


    List<SoundBridgesLoginlogEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}