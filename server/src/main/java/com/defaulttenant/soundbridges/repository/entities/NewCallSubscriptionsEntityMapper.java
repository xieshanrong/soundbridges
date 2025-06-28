package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.NewCallSubscriptionsEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate NewCallSubscriptionsEntity Mapper
*
* @author sys
*/
public interface NewCallSubscriptionsEntityMapper extends ReferenceHandleMapper {

    int insert(NewCallSubscriptionsEntity bean);

    int batchInsert(List<NewCallSubscriptionsEntity> beans);

    int updateBy(NewCallSubscriptionsEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(NewCallSubscriptionsEntity bean);

    int update(NewCallSubscriptionsEntity bean, List<String> updateFields);

    int batchUpdate(List<NewCallSubscriptionsEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    NewCallSubscriptionsEntity selectOne(Long id);


    List<NewCallSubscriptionsEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}