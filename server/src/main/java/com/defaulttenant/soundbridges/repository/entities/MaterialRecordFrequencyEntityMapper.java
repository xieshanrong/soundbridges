package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.MaterialRecordFrequencyEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate MaterialRecordFrequencyEntity Mapper
*
* @author sys
*/
public interface MaterialRecordFrequencyEntityMapper extends ReferenceHandleMapper {

    int insert(MaterialRecordFrequencyEntity bean);

    int batchInsert(List<MaterialRecordFrequencyEntity> beans);

    int updateBy(MaterialRecordFrequencyEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(MaterialRecordFrequencyEntity bean);

    int update(MaterialRecordFrequencyEntity bean, List<String> updateFields);

    int batchUpdate(List<MaterialRecordFrequencyEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    MaterialRecordFrequencyEntity selectOne(Long id);


    List<MaterialRecordFrequencyEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}