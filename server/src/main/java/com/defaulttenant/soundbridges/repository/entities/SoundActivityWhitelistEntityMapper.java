package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SoundActivityWhitelistEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SoundActivityWhitelistEntity Mapper
*
* @author sys
*/
public interface SoundActivityWhitelistEntityMapper extends ReferenceHandleMapper {

    int insert(SoundActivityWhitelistEntity bean);

    int batchInsert(List<SoundActivityWhitelistEntity> beans);

    int updateBy(SoundActivityWhitelistEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SoundActivityWhitelistEntity bean);

    int update(SoundActivityWhitelistEntity bean, List<String> updateFields);

    int batchUpdate(List<SoundActivityWhitelistEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SoundActivityWhitelistEntity selectOne(Long id);


    List<SoundActivityWhitelistEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}