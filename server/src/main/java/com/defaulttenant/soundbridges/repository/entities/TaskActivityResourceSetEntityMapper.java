package com.defaulttenant.soundbridges.repository.entities;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.defaulttenant.soundbridges.domain.entities.TaskActivityResourceSetEntity;
import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.ibatis.annotations.Param;
/**
* auto generate TaskActivityResourceSetEntity Mapper
*
* @author sys
*/
public interface TaskActivityResourceSetEntityMapper extends ReferenceHandleMapper {

    int insert(TaskActivityResourceSetEntity bean);

    int batchInsert(List<TaskActivityResourceSetEntity> beans);

    int updateBy(TaskActivityResourceSetEntity bean, List<String> updateFields, AbstractQueryFilter filter);

    int deleteBy(@Param("filter") AbstractQueryFilter filter);

    int createOrUpdate(TaskActivityResourceSetEntity bean);

    int update(TaskActivityResourceSetEntity bean, List<String> updateFields);

    int batchUpdate(List<TaskActivityResourceSetEntity> beans, List<String> updateFields);

    int delete(Long id);

    int batchDelete(List<Long> ids);

    TaskActivityResourceSetEntity selectOne(Long id);


    List<TaskActivityResourceSetEntity> selectList(@Param("filter") AbstractQueryFilter filter);

    int count(@Param("filter") AbstractQueryFilter filter);
}