package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.FunctionIdConfigEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate FunctionIdConfigEntity Mapper
*
* @author sys
*/
public interface FunctionIdConfigEntityMapper extends ReferenceHandleMapper {

    int insert(FunctionIdConfigEntity bean);

    int batchInsert(List<FunctionIdConfigEntity> beans);

    int updateBy(FunctionIdConfigEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(FunctionIdConfigEntity bean);

    int update(FunctionIdConfigEntity bean, List<String> updateFields);

    int batchUpdate(List<FunctionIdConfigEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    FunctionIdConfigEntity selectOne(Long id);


    List<FunctionIdConfigEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}