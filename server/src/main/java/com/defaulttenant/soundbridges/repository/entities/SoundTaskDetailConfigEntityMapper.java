package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SoundTaskDetailConfigEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SoundTaskDetailConfigEntity Mapper
*
* @author sys
*/
public interface SoundTaskDetailConfigEntityMapper extends ReferenceHandleMapper {

    int insert(SoundTaskDetailConfigEntity bean);

    int batchInsert(List<SoundTaskDetailConfigEntity> beans);

    int updateBy(SoundTaskDetailConfigEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SoundTaskDetailConfigEntity bean);

    int update(SoundTaskDetailConfigEntity bean, List<String> updateFields);

    int batchUpdate(List<SoundTaskDetailConfigEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SoundTaskDetailConfigEntity selectOne(Long id);


    List<SoundTaskDetailConfigEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}