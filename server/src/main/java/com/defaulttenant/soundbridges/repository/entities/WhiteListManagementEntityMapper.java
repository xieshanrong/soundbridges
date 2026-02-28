package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.WhiteListManagementEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate WhiteListManagementEntity Mapper
*
* @author sys
*/
public interface WhiteListManagementEntityMapper extends ReferenceHandleMapper {

    int insert(WhiteListManagementEntity bean);

    int batchInsert(List<WhiteListManagementEntity> beans);

    int updateBy(WhiteListManagementEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(WhiteListManagementEntity bean);

    int update(WhiteListManagementEntity bean, List<String> updateFields);

    int batchUpdate(List<WhiteListManagementEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    WhiteListManagementEntity selectOne(Long id);


    List<WhiteListManagementEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}