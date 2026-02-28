package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainWorstCasesEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate ReportResultsMainWorstCasesEntity Mapper
*
* @author sys
*/
public interface ReportResultsMainWorstCasesEntityMapper extends ReferenceHandleMapper {

    int insert(ReportResultsMainWorstCasesEntity bean);

    int batchInsert(List<ReportResultsMainWorstCasesEntity> beans);

    int updateBy(ReportResultsMainWorstCasesEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(ReportResultsMainWorstCasesEntity bean);

    int update(ReportResultsMainWorstCasesEntity bean, List<String> updateFields);

    int batchUpdate(List<ReportResultsMainWorstCasesEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    ReportResultsMainWorstCasesEntity selectOne(Long id);


    List<ReportResultsMainWorstCasesEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}