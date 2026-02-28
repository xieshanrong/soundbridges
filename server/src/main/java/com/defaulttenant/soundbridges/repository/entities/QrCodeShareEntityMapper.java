package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.QrCodeShareEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate QrCodeShareEntity Mapper
*
* @author sys
*/
public interface QrCodeShareEntityMapper extends ReferenceHandleMapper {

    int insert(QrCodeShareEntity bean);

    int batchInsert(List<QrCodeShareEntity> beans);

    int updateBy(QrCodeShareEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(QrCodeShareEntity bean);

    int update(QrCodeShareEntity bean, List<String> updateFields);

    int batchUpdate(List<QrCodeShareEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    QrCodeShareEntity selectOne(Long id);


    List<QrCodeShareEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}