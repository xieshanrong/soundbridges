package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainDimensionsEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate ReportResultsMainDimensionsEntity Mapper
*
* @author sys
*/
public interface ReportResultsMainDimensionsEntityMapper extends ReferenceHandleMapper {

    int insert(ReportResultsMainDimensionsEntity bean);

    int batchInsert(List<ReportResultsMainDimensionsEntity> beans);

    int updateBy(ReportResultsMainDimensionsEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(ReportResultsMainDimensionsEntity bean);

    int update(ReportResultsMainDimensionsEntity bean, List<String> updateFields);

    int batchUpdate(List<ReportResultsMainDimensionsEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    ReportResultsMainDimensionsEntity selectOne(Long id);


    List<ReportResultsMainDimensionsEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}