package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.SelfDirectedPracticeConfigEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate SelfDirectedPracticeConfigEntity Mapper
*
* @author sys
*/
public interface SelfDirectedPracticeConfigEntityMapper extends ReferenceHandleMapper {

    int insert(SelfDirectedPracticeConfigEntity bean);

    int batchInsert(List<SelfDirectedPracticeConfigEntity> beans);

    int updateBy(SelfDirectedPracticeConfigEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(SelfDirectedPracticeConfigEntity bean);

    int update(SelfDirectedPracticeConfigEntity bean, List<String> updateFields);

    int batchUpdate(List<SelfDirectedPracticeConfigEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    SelfDirectedPracticeConfigEntity selectOne(Long id);


    List<SelfDirectedPracticeConfigEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}