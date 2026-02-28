package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate CloudDiskRecordEntity Mapper
*
* @author sys
*/
public interface CloudDiskRecordEntityMapper extends ReferenceHandleMapper {

    int insert(CloudDiskRecordEntity bean);

    int batchInsert(List<CloudDiskRecordEntity> beans);

    int updateBy(CloudDiskRecordEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(CloudDiskRecordEntity bean);

    int update(CloudDiskRecordEntity bean, List<String> updateFields);

    int batchUpdate(List<CloudDiskRecordEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    CloudDiskRecordEntity selectOne(Long id);


    List<CloudDiskRecordEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}