package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate ReportResultsMainEntity Mapper
*
* @author sys
*/
public interface ReportResultsMainEntityMapper extends ReferenceHandleMapper {

    int insert(ReportResultsMainEntity bean);

    int batchInsert(List<ReportResultsMainEntity> beans);

    int updateBy(ReportResultsMainEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(ReportResultsMainEntity bean);

    int update(ReportResultsMainEntity bean, List<String> updateFields);

    int batchUpdate(List<ReportResultsMainEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    ReportResultsMainEntity selectOne(Long id);


    List<ReportResultsMainEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}