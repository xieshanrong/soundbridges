package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.NewCallIdentifierEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate NewCallIdentifierEntity Mapper
*
* @author sys
*/
public interface NewCallIdentifierEntityMapper extends ReferenceHandleMapper {

    int insert(NewCallIdentifierEntity bean);

    int batchInsert(List<NewCallIdentifierEntity> beans);

    int updateBy(NewCallIdentifierEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(NewCallIdentifierEntity bean);

    int update(NewCallIdentifierEntity bean, List<String> updateFields);

    int batchUpdate(List<NewCallIdentifierEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    NewCallIdentifierEntity selectOne(Long id);


    List<NewCallIdentifierEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}