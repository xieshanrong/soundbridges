package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.LCAPEntityMeta;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate LCAPEntityMeta Mapper
*
* @author sys
*/
public interface LCAPEntityMetaMapper extends ReferenceHandleMapper {

    int insert(LCAPEntityMeta bean);

    int batchInsert(List<LCAPEntityMeta> beans);

    int updateBy(LCAPEntityMeta bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(LCAPEntityMeta bean);

    int update(LCAPEntityMeta bean, List<String> updateFields);

    int batchUpdate(List<LCAPEntityMeta> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    LCAPEntityMeta selectOne(Long id);


    List<LCAPEntityMeta> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}