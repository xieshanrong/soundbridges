package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.BlessingShardRecordsEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate BlessingShardRecordsEntity Mapper
*
* @author sys
*/
public interface BlessingShardRecordsEntityMapper extends ReferenceHandleMapper {

    int insert(BlessingShardRecordsEntity bean);

    int batchInsert(List<BlessingShardRecordsEntity> beans);

    int updateBy(BlessingShardRecordsEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(BlessingShardRecordsEntity bean);

    int update(BlessingShardRecordsEntity bean, List<String> updateFields);

    int batchUpdate(List<BlessingShardRecordsEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    BlessingShardRecordsEntity selectOne(Long id);


    List<BlessingShardRecordsEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}