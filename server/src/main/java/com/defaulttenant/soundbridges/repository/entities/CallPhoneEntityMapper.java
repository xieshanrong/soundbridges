package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.CallPhoneEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate CallPhoneEntity Mapper
*
* @author sys
*/
public interface CallPhoneEntityMapper extends ReferenceHandleMapper {

    int insert(CallPhoneEntity bean);

    int batchInsert(List<CallPhoneEntity> beans);

    int updateBy(CallPhoneEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(CallPhoneEntity bean);

    int update(CallPhoneEntity bean, List<String> updateFields);

    int batchUpdate(List<CallPhoneEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    CallPhoneEntity selectOne(Long id);


    List<CallPhoneEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}