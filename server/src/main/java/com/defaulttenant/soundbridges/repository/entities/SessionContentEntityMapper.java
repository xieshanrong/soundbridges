package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SessionContentEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SessionContentEntity Mapper
*
* @author sys
*/
public interface SessionContentEntityMapper extends ReferenceHandleMapper {

    int insert(SessionContentEntity bean);

    int batchInsert(List<SessionContentEntity> beans);

    int updateBy(SessionContentEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SessionContentEntity bean);

    int update(SessionContentEntity bean, List<String> updateFields);

    int batchUpdate(List<SessionContentEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SessionContentEntity selectOne(Long id);


    List<SessionContentEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}