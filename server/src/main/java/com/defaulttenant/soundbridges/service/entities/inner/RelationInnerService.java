package com.defaulttenant.soundbridges.service.entities.inner;

import java.util.*;
import java.beans.PropertyDescriptor;
import com.defaulttenant.soundbridges.exception.ErrorManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;
import org.springframework.beans.BeanUtils;
import org.springframework.transaction.annotation.Transactional;
import com.netease.codewave.nasl.java.definition.error.DatabaseConstraintViolationError;

import com.defaulttenant.soundbridges.domain.enumeration.*;
import com.defaulttenant.soundbridges.exception.HttpCodeException;
import com.defaulttenant.soundbridges.repository.*;
import com.defaulttenant.soundbridges.repository.entities.LCAPColumnRuleMapper;
import com.defaulttenant.soundbridges.repository.entities.LCAPDataPermissionMapper;
import com.defaulttenant.soundbridges.repository.entities.LCAPPerResMappingMapper;
import com.defaulttenant.soundbridges.repository.entities.LCAPRolePerMappingMapper;
import com.defaulttenant.soundbridges.repository.entities.LCAPRowRuleItemMapper;
import com.defaulttenant.soundbridges.repository.entities.LCAPUserDeptMappingMapper;
import com.defaulttenant.soundbridges.repository.entities.LCAPUserRoleMappingMapper;
import com.defaulttenant.soundbridges.repository.entities.WhiteListManagementEntityMapper;
import com.defaulttenant.soundbridges.util.SpringUtils;

/**
* auto generate RelationInnerService
*
* @author sys
*/
@Service
public class RelationInnerService {
    private Map<String, List<RelationPayload>> relationMap = new HashMap<>();
    private static Logger LOGGER = LoggerFactory.getLogger(RelationInnerService.class);

    public RelationInnerService() {
        relationMap.put("LCAPResource", new ArrayList<>(Arrays.asList(
        new RelationPayload("id", LCAPPerResMappingMapper.class, "resourceId", "cascade")
        )));
        relationMap.put("LCAPDataPermission", new ArrayList<>(Arrays.asList(
        new RelationPayload("id", LCAPRowRuleItemMapper.class, "dataPermissionId", "cascade"),
        new RelationPayload("id", LCAPColumnRuleMapper.class, "dataPermissionId", "cascade")
        )));
        relationMap.put("LCAPUser", new ArrayList<>(Arrays.asList(
        new RelationPayload("userId", LCAPUserRoleMappingMapper.class, "userId", "cascade"),
        new RelationPayload("userId", LCAPUserDeptMappingMapper.class, "userId", "cascade")
        )));
        relationMap.put("FunctionIdConfigEntity", new ArrayList<>(Arrays.asList(
        new RelationPayload("id", WhiteListManagementEntityMapper.class, "functionConfigId", "protect")
        )));
        relationMap.put("LCAPPermission", new ArrayList<>(Arrays.asList(
        new RelationPayload("id", LCAPPerResMappingMapper.class, "permissionId", "cascade"),
        new RelationPayload("id", LCAPRolePerMappingMapper.class, "permissionId", "cascade")
        )));
        relationMap.put("LCAPRole", new ArrayList<>(Arrays.asList(
        new RelationPayload("id", LCAPUserRoleMappingMapper.class, "roleId", "cascade"),
        new RelationPayload("id", LCAPRolePerMappingMapper.class, "roleId", "cascade"),
        new RelationPayload("id", LCAPDataPermissionMapper.class, "roleId", "cascade")
        )));
        relationMap.put("LCAPDepartment", new ArrayList<>(Arrays.asList(
        new RelationPayload("deptId", LCAPUserDeptMappingMapper.class, "deptId", "cascade")
        )));
    }

    @Transactional(rollbackFor = Exception.class)
    public void onDelete(Object entity) {
        try {
            if (relationMap.containsKey(entity.getClass().getSimpleName())) {
                for (RelationPayload relationPayload : relationMap.get(entity.getClass().getSimpleName())) {
                    String beRefProperty = relationPayload.getBeRefProperty();
                    PropertyDescriptor propertyDescriptor = BeanUtils.getPropertyDescriptor(entity.getClass(), beRefProperty);
                    Object propertyVal = propertyDescriptor.getReadMethod().invoke(entity);

                    Class<ReferenceHandleMapper> refEntityMapperClass = (Class<ReferenceHandleMapper>) relationPayload.getRefEntityMapperClass();
                    String refProperty = relationPayload.getRefProperty();
                    ReferenceHandleMapper refEntityMapper = SpringUtils.getBean(refEntityMapperClass);

                    String delRule = relationPayload.getDelRule();
                    if ("cascade".equals(delRule)) {
                        LOGGER.info("cascade delete entity: {}, property {} = {}",
                            entity.getClass().getSimpleName(), refProperty, propertyVal);
                        refEntityMapper.deleteReference(refProperty, propertyVal);
                    } else if ("protect".equals(delRule)) {
                        Long affect = refEntityMapper.existReference(refProperty, propertyVal);
                        if (affect != null && affect > 0) {
                            throw ErrorManager.ofDatabaseConstraintViolationError(ErrorCodeEnum.RELATION_PROTECT.code);
                        }
                    }
                }
            }
        } catch (HttpCodeException ex) {
            throw ex;
        } catch(Exception e) {
            if(e instanceof DatabaseConstraintViolationError){
                throw ErrorManager.ofDatabaseConstraintViolationError(ErrorCodeEnum.RELATION_PROTECT.code);
            }
            throw new HttpCodeException(400, "error: " + e.getMessage());
        }
    }
}