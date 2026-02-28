package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.InviterRecordEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate InviterRecordEntity Mapper
*
* @author sys
*/
public interface InviterRecordEntityMapper extends ReferenceHandleMapper {

    int insert(InviterRecordEntity bean);

    int batchInsert(List<InviterRecordEntity> beans);

    int updateBy(InviterRecordEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(InviterRecordEntity bean);

    int update(InviterRecordEntity bean, List<String> updateFields);

    int batchUpdate(List<InviterRecordEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    InviterRecordEntity selectOne(Long id);


    List<InviterRecordEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}