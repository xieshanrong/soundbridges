package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.UserCancelRecordEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate UserCancelRecordEntity Mapper
*
* @author sys
*/
public interface UserCancelRecordEntityMapper extends ReferenceHandleMapper {

    int insert(UserCancelRecordEntity bean);

    int batchInsert(List<UserCancelRecordEntity> beans);

    int updateBy(UserCancelRecordEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(UserCancelRecordEntity bean);

    int update(UserCancelRecordEntity bean, List<String> updateFields);

    int batchUpdate(List<UserCancelRecordEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    UserCancelRecordEntity selectOne(Long id);


    List<UserCancelRecordEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}