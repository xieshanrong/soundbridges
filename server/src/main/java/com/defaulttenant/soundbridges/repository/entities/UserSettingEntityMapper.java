package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.UserSettingEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate UserSettingEntity Mapper
*
* @author sys
*/
public interface UserSettingEntityMapper extends ReferenceHandleMapper {

    int insert(UserSettingEntity bean);

    int batchInsert(List<UserSettingEntity> beans);

    int updateBy(UserSettingEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(UserSettingEntity bean);

    int update(UserSettingEntity bean, List<String> updateFields);

    int batchUpdate(List<UserSettingEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    UserSettingEntity selectOne(Long id);


    List<UserSettingEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}