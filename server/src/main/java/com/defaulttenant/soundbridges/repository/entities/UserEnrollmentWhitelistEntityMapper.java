package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentWhitelistEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate UserEnrollmentWhitelistEntity Mapper
*
* @author sys
*/
public interface UserEnrollmentWhitelistEntityMapper extends ReferenceHandleMapper {

    int insert(UserEnrollmentWhitelistEntity bean);

    int batchInsert(List<UserEnrollmentWhitelistEntity> beans);

    int updateBy(UserEnrollmentWhitelistEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(UserEnrollmentWhitelistEntity bean);

    int update(UserEnrollmentWhitelistEntity bean, List<String> updateFields);

    int batchUpdate(List<UserEnrollmentWhitelistEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    UserEnrollmentWhitelistEntity selectOne(Long id);


    List<UserEnrollmentWhitelistEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}