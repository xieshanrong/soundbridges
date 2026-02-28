package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentFailureListEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate UserEnrollmentFailureListEntity Mapper
*
* @author sys
*/
public interface UserEnrollmentFailureListEntityMapper extends ReferenceHandleMapper {

    int insert(UserEnrollmentFailureListEntity bean);

    int batchInsert(List<UserEnrollmentFailureListEntity> beans);

    int updateBy(UserEnrollmentFailureListEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(UserEnrollmentFailureListEntity bean);

    int update(UserEnrollmentFailureListEntity bean, List<String> updateFields);

    int batchUpdate(List<UserEnrollmentFailureListEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    UserEnrollmentFailureListEntity selectOne(Long id);


    List<UserEnrollmentFailureListEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}