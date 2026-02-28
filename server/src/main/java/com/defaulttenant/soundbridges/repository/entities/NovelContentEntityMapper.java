package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.NovelContentEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate NovelContentEntity Mapper
*
* @author sys
*/
public interface NovelContentEntityMapper extends ReferenceHandleMapper {

    int insert(NovelContentEntity bean);

    int batchInsert(List<NovelContentEntity> beans);

    int updateBy(NovelContentEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(NovelContentEntity bean);

    int update(NovelContentEntity bean, List<String> updateFields);

    int batchUpdate(List<NovelContentEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    NovelContentEntity selectOne(Long id);


    List<NovelContentEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}