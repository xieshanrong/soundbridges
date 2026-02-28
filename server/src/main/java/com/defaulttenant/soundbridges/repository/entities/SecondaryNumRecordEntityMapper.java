package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SecondaryNumRecordEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SecondaryNumRecordEntity Mapper
*
* @author sys
*/
public interface SecondaryNumRecordEntityMapper extends ReferenceHandleMapper {

    int insert(SecondaryNumRecordEntity bean);

    int batchInsert(List<SecondaryNumRecordEntity> beans);

    int updateBy(SecondaryNumRecordEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SecondaryNumRecordEntity bean);

    int update(SecondaryNumRecordEntity bean, List<String> updateFields);

    int batchUpdate(List<SecondaryNumRecordEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SecondaryNumRecordEntity selectOne(Long id);


    List<SecondaryNumRecordEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}