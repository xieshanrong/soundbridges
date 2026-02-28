package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.AgreementEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate AgreementEntity Mapper
*
* @author sys
*/
public interface AgreementEntityMapper extends ReferenceHandleMapper {

    int insert(AgreementEntity bean);

    int batchInsert(List<AgreementEntity> beans);

    int updateBy(AgreementEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(AgreementEntity bean);

    int update(AgreementEntity bean, List<String> updateFields);

    int batchUpdate(List<AgreementEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    AgreementEntity selectOne(Long id);


    List<AgreementEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}