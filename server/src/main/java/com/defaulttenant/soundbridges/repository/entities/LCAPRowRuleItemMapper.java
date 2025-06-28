package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.LCAPRowRuleItem;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate LCAPRowRuleItem Mapper
*
* @author sys
*/
public interface LCAPRowRuleItemMapper extends ReferenceHandleMapper {

    int insert(LCAPRowRuleItem bean);

    int batchInsert(List<LCAPRowRuleItem> beans);

    int updateBy(LCAPRowRuleItem bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(LCAPRowRuleItem bean);

    int update(LCAPRowRuleItem bean, List<String> updateFields);

    int batchUpdate(List<LCAPRowRuleItem> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    LCAPRowRuleItem selectOne(Long id);


    List<LCAPRowRuleItem> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}