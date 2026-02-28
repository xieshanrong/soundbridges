package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SoundActivityEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SoundActivityEntity Mapper
*
* @author sys
*/
public interface SoundActivityEntityMapper extends ReferenceHandleMapper {

    int insert(SoundActivityEntity bean);

    int batchInsert(List<SoundActivityEntity> beans);

    int updateBy(SoundActivityEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SoundActivityEntity bean);

    int update(SoundActivityEntity bean, List<String> updateFields);

    int batchUpdate(List<SoundActivityEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SoundActivityEntity selectOne(Long id);


    List<SoundActivityEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}