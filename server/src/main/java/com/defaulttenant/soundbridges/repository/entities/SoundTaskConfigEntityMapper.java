package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SoundTaskConfigEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SoundTaskConfigEntity Mapper
*
* @author sys
*/
public interface SoundTaskConfigEntityMapper extends ReferenceHandleMapper {

    int insert(SoundTaskConfigEntity bean);

    int batchInsert(List<SoundTaskConfigEntity> beans);

    int updateBy(SoundTaskConfigEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SoundTaskConfigEntity bean);

    int update(SoundTaskConfigEntity bean, List<String> updateFields);

    int batchUpdate(List<SoundTaskConfigEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SoundTaskConfigEntity selectOne(Long id);


    List<SoundTaskConfigEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}