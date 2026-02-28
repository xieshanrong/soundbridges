package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.QuickCateContentEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate QuickCateContentEntity Mapper
*
* @author sys
*/
public interface QuickCateContentEntityMapper extends ReferenceHandleMapper {

    int insert(QuickCateContentEntity bean);

    int batchInsert(List<QuickCateContentEntity> beans);

    int updateBy(QuickCateContentEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(QuickCateContentEntity bean);

    int update(QuickCateContentEntity bean, List<String> updateFields);

    int batchUpdate(List<QuickCateContentEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    QuickCateContentEntity selectOne(Long id);


    List<QuickCateContentEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}