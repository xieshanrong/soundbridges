package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.MessageTokenEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate MessageTokenEntity Mapper
*
* @author sys
*/
public interface MessageTokenEntityMapper extends ReferenceHandleMapper {

    int insert(MessageTokenEntity bean);

    int batchInsert(List<MessageTokenEntity> beans);

    int updateBy(MessageTokenEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(MessageTokenEntity bean);

    int update(MessageTokenEntity bean, List<String> updateFields);

    int batchUpdate(List<MessageTokenEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    MessageTokenEntity selectOne(Long id);


    List<MessageTokenEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}