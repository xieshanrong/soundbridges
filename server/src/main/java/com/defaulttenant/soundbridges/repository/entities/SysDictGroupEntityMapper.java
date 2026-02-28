package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SysDictGroupEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SysDictGroupEntity Mapper
*
* @author sys
*/
public interface SysDictGroupEntityMapper extends ReferenceHandleMapper {

    int insert(SysDictGroupEntity bean);

    int batchInsert(List<SysDictGroupEntity> beans);

    int updateBy(SysDictGroupEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SysDictGroupEntity bean);

    int update(SysDictGroupEntity bean, List<String> updateFields);

    int batchUpdate(List<SysDictGroupEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SysDictGroupEntity selectOne(Long id);


    List<SysDictGroupEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}