package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.Self_directedPracticeRecordEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate Self_directedPracticeRecordEntity Mapper
*
* @author sys
*/
public interface Self_directedPracticeRecordEntityMapper extends ReferenceHandleMapper {

    int insert(Self_directedPracticeRecordEntity bean);

    int batchInsert(List<Self_directedPracticeRecordEntity> beans);

    int updateBy(Self_directedPracticeRecordEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(Self_directedPracticeRecordEntity bean);

    int update(Self_directedPracticeRecordEntity bean, List<String> updateFields);

    int batchUpdate(List<Self_directedPracticeRecordEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    Self_directedPracticeRecordEntity selectOne(Long id);


    List<Self_directedPracticeRecordEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}