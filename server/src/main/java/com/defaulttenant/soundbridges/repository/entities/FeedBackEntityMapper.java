package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.FeedBackEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate FeedBackEntity Mapper
*
* @author sys
*/
public interface FeedBackEntityMapper extends ReferenceHandleMapper {

    int insert(FeedBackEntity bean);

    int batchInsert(List<FeedBackEntity> beans);

    int updateBy(FeedBackEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(FeedBackEntity bean);

    int update(FeedBackEntity bean, List<String> updateFields);

    int batchUpdate(List<FeedBackEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    FeedBackEntity selectOne(Long id);


    List<FeedBackEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}