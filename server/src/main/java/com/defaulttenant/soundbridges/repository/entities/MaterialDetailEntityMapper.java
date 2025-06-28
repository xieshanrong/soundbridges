package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate MaterialDetailEntity Mapper
*
* @author sys
*/
public interface MaterialDetailEntityMapper extends ReferenceHandleMapper {

    int insert(MaterialDetailEntity bean);

    int batchInsert(List<MaterialDetailEntity> beans);

    int updateBy(MaterialDetailEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(MaterialDetailEntity bean);

    int update(MaterialDetailEntity bean, List<String> updateFields);

    int batchUpdate(List<MaterialDetailEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    MaterialDetailEntity selectOne(Long id);


    List<MaterialDetailEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}