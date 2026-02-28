package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.TextToSpeechRecordingEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate TextToSpeechRecordingEntity Mapper
*
* @author sys
*/
public interface TextToSpeechRecordingEntityMapper extends ReferenceHandleMapper {

    int insert(TextToSpeechRecordingEntity bean);

    int batchInsert(List<TextToSpeechRecordingEntity> beans);

    int updateBy(TextToSpeechRecordingEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(TextToSpeechRecordingEntity bean);

    int update(TextToSpeechRecordingEntity bean, List<String> updateFields);

    int batchUpdate(List<TextToSpeechRecordingEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    TextToSpeechRecordingEntity selectOne(Long id);


    List<TextToSpeechRecordingEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}