package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.TimbreSynthesisWhitelistEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate TimbreSynthesisWhitelistEntity Mapper
*
* @author sys
*/
public interface TimbreSynthesisWhitelistEntityMapper extends ReferenceHandleMapper {

    int insert(TimbreSynthesisWhitelistEntity bean);

    int batchInsert(List<TimbreSynthesisWhitelistEntity> beans);

    int updateBy(TimbreSynthesisWhitelistEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(TimbreSynthesisWhitelistEntity bean);

    int update(TimbreSynthesisWhitelistEntity bean, List<String> updateFields);

    int batchUpdate(List<TimbreSynthesisWhitelistEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    TimbreSynthesisWhitelistEntity selectOne(Long id);


    List<TimbreSynthesisWhitelistEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}