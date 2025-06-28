package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate ReadingMaterialCategoryEntity Mapper
*
* @author sys
*/
public interface ReadingMaterialCategoryEntityMapper extends ReferenceHandleMapper {

    int insert(ReadingMaterialCategoryEntity bean);

    int batchInsert(List<ReadingMaterialCategoryEntity> beans);

    int updateBy(ReadingMaterialCategoryEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(ReadingMaterialCategoryEntity bean);

    int update(ReadingMaterialCategoryEntity bean, List<String> updateFields);

    int batchUpdate(List<ReadingMaterialCategoryEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    ReadingMaterialCategoryEntity selectOne(Long id);


    List<ReadingMaterialCategoryEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}