package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.NovelChapterReadEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate NovelChapterReadEntity Mapper
*
* @author sys
*/
public interface NovelChapterReadEntityMapper extends ReferenceHandleMapper {

    int insert(NovelChapterReadEntity bean);

    int batchInsert(List<NovelChapterReadEntity> beans);

    int updateBy(NovelChapterReadEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(NovelChapterReadEntity bean);

    int update(NovelChapterReadEntity bean, List<String> updateFields);

    int batchUpdate(List<NovelChapterReadEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    NovelChapterReadEntity selectOne(Long id);


    List<NovelChapterReadEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}