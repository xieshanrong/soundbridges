package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate FileUploadRecordEntity Mapper
*
* @author sys
*/
public interface FileUploadRecordEntityMapper extends ReferenceHandleMapper {

    int insert(FileUploadRecordEntity bean);

    int batchInsert(List<FileUploadRecordEntity> beans);

    int updateBy(FileUploadRecordEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(FileUploadRecordEntity bean);

    int update(FileUploadRecordEntity bean, List<String> updateFields);

    int batchUpdate(List<FileUploadRecordEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    FileUploadRecordEntity selectOne(Long id);


    List<FileUploadRecordEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}