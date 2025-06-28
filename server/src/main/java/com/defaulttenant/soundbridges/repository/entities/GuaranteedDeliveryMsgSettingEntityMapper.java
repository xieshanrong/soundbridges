package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgSettingEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate GuaranteedDeliveryMsgSettingEntity Mapper
*
* @author sys
*/
public interface GuaranteedDeliveryMsgSettingEntityMapper extends ReferenceHandleMapper {

    int insert(GuaranteedDeliveryMsgSettingEntity bean);

    int batchInsert(List<GuaranteedDeliveryMsgSettingEntity> beans);

    int updateBy(GuaranteedDeliveryMsgSettingEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(GuaranteedDeliveryMsgSettingEntity bean);

    int update(GuaranteedDeliveryMsgSettingEntity bean, List<String> updateFields);

    int batchUpdate(List<GuaranteedDeliveryMsgSettingEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    GuaranteedDeliveryMsgSettingEntity selectOne(Long id);


    List<GuaranteedDeliveryMsgSettingEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}