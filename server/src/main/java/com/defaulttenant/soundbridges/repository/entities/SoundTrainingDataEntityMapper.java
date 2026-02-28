package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SoundTrainingDataEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SoundTrainingDataEntity Mapper
*
* @author sys
*/
public interface SoundTrainingDataEntityMapper extends ReferenceHandleMapper {

    int insert(SoundTrainingDataEntity bean);

    int batchInsert(List<SoundTrainingDataEntity> beans);

    int updateBy(SoundTrainingDataEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SoundTrainingDataEntity bean);

    int update(SoundTrainingDataEntity bean, List<String> updateFields);

    int batchUpdate(List<SoundTrainingDataEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SoundTrainingDataEntity selectOne(Long id);


    List<SoundTrainingDataEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}