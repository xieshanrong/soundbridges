package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SmsSendRecordEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SmsSendRecordEntity Mapper
*
* @author sys
*/
public interface SmsSendRecordEntityMapper extends ReferenceHandleMapper {

    int insert(SmsSendRecordEntity bean);

    int batchInsert(List<SmsSendRecordEntity> beans);

    int updateBy(SmsSendRecordEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SmsSendRecordEntity bean);

    int update(SmsSendRecordEntity bean, List<String> updateFields);

    int batchUpdate(List<SmsSendRecordEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SmsSendRecordEntity selectOne(Long id);


    List<SmsSendRecordEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}