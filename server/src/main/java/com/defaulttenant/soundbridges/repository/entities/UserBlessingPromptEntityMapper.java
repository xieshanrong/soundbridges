package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.UserBlessingPromptEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate UserBlessingPromptEntity Mapper
*
* @author sys
*/
public interface UserBlessingPromptEntityMapper extends ReferenceHandleMapper {

    int insert(UserBlessingPromptEntity bean);

    int batchInsert(List<UserBlessingPromptEntity> beans);

    int updateBy(UserBlessingPromptEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(UserBlessingPromptEntity bean);

    int update(UserBlessingPromptEntity bean, List<String> updateFields);

    int batchUpdate(List<UserBlessingPromptEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    UserBlessingPromptEntity selectOne(Long id);


    List<UserBlessingPromptEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}