package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SessionContentAIEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SessionContentAIEntity Mapper
*
* @author sys
*/
public interface SessionContentAIEntityMapper extends ReferenceHandleMapper {

    int insert(SessionContentAIEntity bean);

    int batchInsert(List<SessionContentAIEntity> beans);

    int updateBy(SessionContentAIEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SessionContentAIEntity bean);

    int update(SessionContentAIEntity bean, List<String> updateFields);

    int batchUpdate(List<SessionContentAIEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SessionContentAIEntity selectOne(Long id);


    List<SessionContentAIEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}