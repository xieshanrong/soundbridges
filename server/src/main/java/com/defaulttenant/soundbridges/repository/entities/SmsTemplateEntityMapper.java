package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SmsTemplateEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SmsTemplateEntity Mapper
*
* @author sys
*/
public interface SmsTemplateEntityMapper extends ReferenceHandleMapper {

    int insert(SmsTemplateEntity bean);

    int batchInsert(List<SmsTemplateEntity> beans);

    int updateBy(SmsTemplateEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SmsTemplateEntity bean);

    int update(SmsTemplateEntity bean, List<String> updateFields);

    int batchUpdate(List<SmsTemplateEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SmsTemplateEntity selectOne(Long id);


    List<SmsTemplateEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}