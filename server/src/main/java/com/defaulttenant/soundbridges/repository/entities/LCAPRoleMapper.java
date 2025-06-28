package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.LCAPRole;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate LCAPRole Mapper
*
* @author sys
*/
public interface LCAPRoleMapper extends ReferenceHandleMapper {

    int insert(LCAPRole bean);

    int batchInsert(List<LCAPRole> beans);

    int updateBy(LCAPRole bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(LCAPRole bean);

    int update(LCAPRole bean, List<String> updateFields);

    int batchUpdate(List<LCAPRole> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    LCAPRole selectOne(Long id);


    List<LCAPRole> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}