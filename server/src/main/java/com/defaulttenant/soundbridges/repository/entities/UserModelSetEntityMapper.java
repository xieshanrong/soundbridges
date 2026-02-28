package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.UserModelSetEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate UserModelSetEntity Mapper
*
* @author sys
*/
public interface UserModelSetEntityMapper extends ReferenceHandleMapper {

    int insert(UserModelSetEntity bean);

    int batchInsert(List<UserModelSetEntity> beans);

    int updateBy(UserModelSetEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(UserModelSetEntity bean);

    int update(UserModelSetEntity bean, List<String> updateFields);

    int batchUpdate(List<UserModelSetEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    UserModelSetEntity selectOne(Long id);


    List<UserModelSetEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}