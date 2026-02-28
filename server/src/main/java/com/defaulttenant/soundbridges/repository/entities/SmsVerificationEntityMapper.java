package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SmsVerificationEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SmsVerificationEntity Mapper
*
* @author sys
*/
public interface SmsVerificationEntityMapper extends ReferenceHandleMapper {

    int insert(SmsVerificationEntity bean);

    int batchInsert(List<SmsVerificationEntity> beans);

    int updateBy(SmsVerificationEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SmsVerificationEntity bean);

    int update(SmsVerificationEntity bean, List<String> updateFields);

    int batchUpdate(List<SmsVerificationEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SmsVerificationEntity selectOne(Long id);


    List<SmsVerificationEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}