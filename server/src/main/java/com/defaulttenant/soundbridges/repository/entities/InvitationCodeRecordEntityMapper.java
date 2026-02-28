package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.InvitationCodeRecordEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate InvitationCodeRecordEntity Mapper
*
* @author sys
*/
public interface InvitationCodeRecordEntityMapper extends ReferenceHandleMapper {

    int insert(InvitationCodeRecordEntity bean);

    int batchInsert(List<InvitationCodeRecordEntity> beans);

    int updateBy(InvitationCodeRecordEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(InvitationCodeRecordEntity bean);

    int update(InvitationCodeRecordEntity bean, List<String> updateFields);

    int batchUpdate(List<InvitationCodeRecordEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    InvitationCodeRecordEntity selectOne(Long id);


    List<InvitationCodeRecordEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}