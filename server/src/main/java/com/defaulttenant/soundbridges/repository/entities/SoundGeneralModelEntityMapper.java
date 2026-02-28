package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SoundGeneralModelEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SoundGeneralModelEntity Mapper
*
* @author sys
*/
public interface SoundGeneralModelEntityMapper extends ReferenceHandleMapper {

    int insert(SoundGeneralModelEntity bean);

    int batchInsert(List<SoundGeneralModelEntity> beans);

    int updateBy(SoundGeneralModelEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SoundGeneralModelEntity bean);

    int update(SoundGeneralModelEntity bean, List<String> updateFields);

    int batchUpdate(List<SoundGeneralModelEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SoundGeneralModelEntity selectOne(Long id);


    List<SoundGeneralModelEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}