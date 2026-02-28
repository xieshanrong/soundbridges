package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SoundMaterialConfigEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SoundMaterialConfigEntity Mapper
*
* @author sys
*/
public interface SoundMaterialConfigEntityMapper extends ReferenceHandleMapper {

    int insert(SoundMaterialConfigEntity bean);

    int batchInsert(List<SoundMaterialConfigEntity> beans);

    int updateBy(SoundMaterialConfigEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SoundMaterialConfigEntity bean);

    int update(SoundMaterialConfigEntity bean, List<String> updateFields);

    int batchUpdate(List<SoundMaterialConfigEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SoundMaterialConfigEntity selectOne(Long id);


    List<SoundMaterialConfigEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}