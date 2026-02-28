package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.BannerConfigEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate BannerConfigEntity Mapper
*
* @author sys
*/
public interface BannerConfigEntityMapper extends ReferenceHandleMapper {

    int insert(BannerConfigEntity bean);

    int batchInsert(List<BannerConfigEntity> beans);

    int updateBy(BannerConfigEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(BannerConfigEntity bean);

    int update(BannerConfigEntity bean, List<String> updateFields);

    int batchUpdate(List<BannerConfigEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    BannerConfigEntity selectOne(Long id);


    List<BannerConfigEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}