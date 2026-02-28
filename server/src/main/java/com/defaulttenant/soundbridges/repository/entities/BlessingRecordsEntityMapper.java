package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.BlessingRecordsEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate BlessingRecordsEntity Mapper
*
* @author sys
*/
public interface BlessingRecordsEntityMapper extends ReferenceHandleMapper {

    int insert(BlessingRecordsEntity bean);

    int batchInsert(List<BlessingRecordsEntity> beans);

    int updateBy(BlessingRecordsEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(BlessingRecordsEntity bean);

    int update(BlessingRecordsEntity bean, List<String> updateFields);

    int batchUpdate(List<BlessingRecordsEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    BlessingRecordsEntity selectOne(Long id);


    List<BlessingRecordsEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}