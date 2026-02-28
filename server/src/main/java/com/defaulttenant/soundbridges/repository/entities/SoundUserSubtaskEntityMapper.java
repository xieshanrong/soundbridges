package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SoundUserSubtaskEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SoundUserSubtaskEntity Mapper
*
* @author sys
*/
public interface SoundUserSubtaskEntityMapper extends ReferenceHandleMapper {

    int insert(SoundUserSubtaskEntity bean);

    int batchInsert(List<SoundUserSubtaskEntity> beans);

    int updateBy(SoundUserSubtaskEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SoundUserSubtaskEntity bean);

    int update(SoundUserSubtaskEntity bean, List<String> updateFields);

    int batchUpdate(List<SoundUserSubtaskEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SoundUserSubtaskEntity selectOne(Long id);


    List<SoundUserSubtaskEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}