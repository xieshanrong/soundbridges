package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.ActivityResourceAllocationEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate ActivityResourceAllocationEntity Mapper
*
* @author sys
*/
public interface ActivityResourceAllocationEntityMapper extends ReferenceHandleMapper {

    int insert(ActivityResourceAllocationEntity bean);

    int batchInsert(List<ActivityResourceAllocationEntity> beans);

    int updateBy(ActivityResourceAllocationEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(ActivityResourceAllocationEntity bean);

    int update(ActivityResourceAllocationEntity bean, List<String> updateFields);

    int batchUpdate(List<ActivityResourceAllocationEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    ActivityResourceAllocationEntity selectOne(Long id);


    List<ActivityResourceAllocationEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}