package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.CatalogRecordsEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate CatalogRecordsEntity Mapper
*
* @author sys
*/
public interface CatalogRecordsEntityMapper extends ReferenceHandleMapper {

    int insert(CatalogRecordsEntity bean);

    int batchInsert(List<CatalogRecordsEntity> beans);

    int updateBy(CatalogRecordsEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(CatalogRecordsEntity bean);

    int update(CatalogRecordsEntity bean, List<String> updateFields);

    int batchUpdate(List<CatalogRecordsEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    CatalogRecordsEntity selectOne(Long id);


    List<CatalogRecordsEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}