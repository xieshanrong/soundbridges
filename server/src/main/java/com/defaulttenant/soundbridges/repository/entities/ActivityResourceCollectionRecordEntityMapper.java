package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.ActivityResourceCollectionRecordEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate ActivityResourceCollectionRecordEntity Mapper
*
* @author sys
*/
public interface ActivityResourceCollectionRecordEntityMapper extends ReferenceHandleMapper {

    int insert(ActivityResourceCollectionRecordEntity bean);

    int batchInsert(List<ActivityResourceCollectionRecordEntity> beans);

    int updateBy(ActivityResourceCollectionRecordEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(ActivityResourceCollectionRecordEntity bean);

    int update(ActivityResourceCollectionRecordEntity bean, List<String> updateFields);

    int batchUpdate(List<ActivityResourceCollectionRecordEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    ActivityResourceCollectionRecordEntity selectOne(Long id);


    List<ActivityResourceCollectionRecordEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}