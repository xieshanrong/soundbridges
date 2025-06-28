package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgConfigEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate GuaranteedDeliveryMsgConfigEntity Mapper
*
* @author sys
*/
public interface GuaranteedDeliveryMsgConfigEntityMapper extends ReferenceHandleMapper {

    int insert(GuaranteedDeliveryMsgConfigEntity bean);

    int batchInsert(List<GuaranteedDeliveryMsgConfigEntity> beans);

    int updateBy(GuaranteedDeliveryMsgConfigEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(GuaranteedDeliveryMsgConfigEntity bean);

    int update(GuaranteedDeliveryMsgConfigEntity bean, List<String> updateFields);

    int batchUpdate(List<GuaranteedDeliveryMsgConfigEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    GuaranteedDeliveryMsgConfigEntity selectOne(Long id);


    List<GuaranteedDeliveryMsgConfigEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}