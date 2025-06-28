package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.UserWaringEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate UserWaringEntity Mapper
*
* @author sys
*/
public interface UserWaringEntityMapper extends ReferenceHandleMapper {

    int insert(UserWaringEntity bean);

    int batchInsert(List<UserWaringEntity> beans);

    int updateBy(UserWaringEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(UserWaringEntity bean);

    int update(UserWaringEntity bean, List<String> updateFields);

    int batchUpdate(List<UserWaringEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    UserWaringEntity selectOne(Long id);


    List<UserWaringEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}