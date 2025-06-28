package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SoundBridgesTempTokenEntity Mapper
*
* @author sys
*/
public interface SoundBridgesTempTokenEntityMapper extends ReferenceHandleMapper {

    int insert(SoundBridgesTempTokenEntity bean);

    int batchInsert(List<SoundBridgesTempTokenEntity> beans);

    int updateBy(SoundBridgesTempTokenEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SoundBridgesTempTokenEntity bean);

    int update(SoundBridgesTempTokenEntity bean, List<String> updateFields);

    int batchUpdate(List<SoundBridgesTempTokenEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SoundBridgesTempTokenEntity selectOne(Long id);


    List<SoundBridgesTempTokenEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}