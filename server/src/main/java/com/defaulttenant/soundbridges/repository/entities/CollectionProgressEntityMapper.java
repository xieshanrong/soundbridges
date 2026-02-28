package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.CollectionProgressEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate CollectionProgressEntity Mapper
*
* @author sys
*/
public interface CollectionProgressEntityMapper extends ReferenceHandleMapper {

    int insert(CollectionProgressEntity bean);

    int batchInsert(List<CollectionProgressEntity> beans);

    int updateBy(CollectionProgressEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(CollectionProgressEntity bean);

    int update(CollectionProgressEntity bean, List<String> updateFields);

    int batchUpdate(List<CollectionProgressEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    CollectionProgressEntity selectOne(Long id);


    List<CollectionProgressEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}