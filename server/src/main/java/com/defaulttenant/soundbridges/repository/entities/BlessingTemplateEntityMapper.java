package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.BlessingTemplateEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate BlessingTemplateEntity Mapper
*
* @author sys
*/
public interface BlessingTemplateEntityMapper extends ReferenceHandleMapper {

    int insert(BlessingTemplateEntity bean);

    int batchInsert(List<BlessingTemplateEntity> beans);

    int updateBy(BlessingTemplateEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(BlessingTemplateEntity bean);

    int update(BlessingTemplateEntity bean, List<String> updateFields);

    int batchUpdate(List<BlessingTemplateEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    BlessingTemplateEntity selectOne(Long id);


    List<BlessingTemplateEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}