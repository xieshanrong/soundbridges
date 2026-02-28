package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.InviteSoundRewardEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate InviteSoundRewardEntity Mapper
*
* @author sys
*/
public interface InviteSoundRewardEntityMapper extends ReferenceHandleMapper {

    int insert(InviteSoundRewardEntity bean);

    int batchInsert(List<InviteSoundRewardEntity> beans);

    int updateBy(InviteSoundRewardEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(InviteSoundRewardEntity bean);

    int update(InviteSoundRewardEntity bean, List<String> updateFields);

    int batchUpdate(List<InviteSoundRewardEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    InviteSoundRewardEntity selectOne(Long id);


    List<InviteSoundRewardEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}