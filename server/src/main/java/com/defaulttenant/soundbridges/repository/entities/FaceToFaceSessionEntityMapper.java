package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.FaceToFaceSessionEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate FaceToFaceSessionEntity Mapper
*
* @author sys
*/
public interface FaceToFaceSessionEntityMapper extends ReferenceHandleMapper {

    int insert(FaceToFaceSessionEntity bean);

    int batchInsert(List<FaceToFaceSessionEntity> beans);

    int updateBy(FaceToFaceSessionEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(FaceToFaceSessionEntity bean);

    int update(FaceToFaceSessionEntity bean, List<String> updateFields);

    int batchUpdate(List<FaceToFaceSessionEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    FaceToFaceSessionEntity selectOne(Long id);


    List<FaceToFaceSessionEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}