package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.ReviewInteractionsEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate ReviewInteractionsEntity Mapper
*
* @author sys
*/
public interface ReviewInteractionsEntityMapper extends ReferenceHandleMapper {

    int insert(ReviewInteractionsEntity bean);

    int batchInsert(List<ReviewInteractionsEntity> beans);

    int updateBy(ReviewInteractionsEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(ReviewInteractionsEntity bean);

    int update(ReviewInteractionsEntity bean, List<String> updateFields);

    int batchUpdate(List<ReviewInteractionsEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    ReviewInteractionsEntity selectOne(Long id);


    List<ReviewInteractionsEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}