package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.QuickCateEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate QuickCateEntity Mapper
*
* @author sys
*/
public interface QuickCateEntityMapper extends ReferenceHandleMapper {

    int insert(QuickCateEntity bean);

    int batchInsert(List<QuickCateEntity> beans);

    int updateBy(QuickCateEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(QuickCateEntity bean);

    int update(QuickCateEntity bean, List<String> updateFields);

    int batchUpdate(List<QuickCateEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    QuickCateEntity selectOne(Long id);


    List<QuickCateEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}