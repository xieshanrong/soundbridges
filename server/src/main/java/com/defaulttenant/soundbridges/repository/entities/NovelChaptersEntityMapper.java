package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.NovelChaptersEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate NovelChaptersEntity Mapper
*
* @author sys
*/
public interface NovelChaptersEntityMapper extends ReferenceHandleMapper {

    int insert(NovelChaptersEntity bean);

    int batchInsert(List<NovelChaptersEntity> beans);

    int updateBy(NovelChaptersEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(NovelChaptersEntity bean);

    int update(NovelChaptersEntity bean, List<String> updateFields);

    int batchUpdate(List<NovelChaptersEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    NovelChaptersEntity selectOne(Long id);


    List<NovelChaptersEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}