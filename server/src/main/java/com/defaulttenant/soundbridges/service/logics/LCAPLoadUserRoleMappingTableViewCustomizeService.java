package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserRoleMapping; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8000414D9557144657679CBBD917E6FE; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LCAPLoadUserRoleMappingTableViewCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.lang.reflect.Field; 
import java.util.HashMap; 
import java.util.LinkedHashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 
import org.springframework.util.ReflectionUtils; 

@Service
public class LCAPLoadUserRoleMappingTableViewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPLoadUserRoleMappingTableViewCustomizeServiceMapper lCAPLoadUserRoleMappingTableViewCustomizeServiceMapper;

    public AnonymousStructure_8000414D9557144657679CBBD917E6FE lCAPLoadUserRoleMappingTableView(Long page, Long size, String sort, String order, LCAPUserRoleMapping filter) {
        if (sort == null) {
            sort = ""; 
        } 

        if (order == null) {
            order = ""; 
        } 

        AnonymousStructure_8000414D9557144657679CBBD917E6FE result = new AnonymousStructure_8000414D9557144657679CBBD917E6FE();
        result = Buildins.function().createListPage(lCAPLoadUserRoleMappingTableViewCustomizeServiceMapper.getAnonymousStructure_D3C141F14DDB285E013F326A05141913(filter, page, size, getTableField("AnonymousStructure_D3C141F14DDB285E013F326A05141913", sort), order), lCAPLoadUserRoleMappingTableViewCustomizeServiceMapper.countAnonymousStructure_D3C141F14DDB285E013F326A05141913(filter, page, size, getTableField("AnonymousStructure_D3C141F14DDB285E013F326A05141913", sort), order).intValue(), AnonymousStructure_8000414D9557144657679CBBD917E6FE.class); 
        return result;
    } 

    public void LCAPLoadUserRoleMappingTableViewValidateDefaultValue(Object ext) throws Exception {
        try {
            Field sort = ReflectionUtils.findField(ext.getClass(), "sort");
            if (sort != null) {
                ReflectionUtils.makeAccessible(sort);
                if (ReflectionUtils.getField(sort, ext) == null) {
                    ReflectionUtils.setField(sort, ext, "");
                } 

            } 

            Field order = ReflectionUtils.findField(ext.getClass(), "order");
            if (order != null) {
                ReflectionUtils.makeAccessible(order);
                if (ReflectionUtils.getField(order, ext) == null) {
                    ReflectionUtils.setField(order, ext, "");
                } 

            } 

        } catch (Exception e) {
            LCAP_LOGGER.error("validate rule set default value error", e);
            throw e; 
        } 
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LCAPLoadUserRoleMappingTableViewCustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_D3C141F14DDB285E013F326A05141913", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPUserRoleMapping.id", "`lcap_user_role_mapping_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPUserRoleMapping.createdTime", "`lcap_user_role_mapping_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPUserRoleMapping.updatedTime", "`lcap_user_role_mapping_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPUserRoleMapping.createdBy", "`lcap_user_role_mapping_49dec6`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPUserRoleMapping.updatedBy", "`lcap_user_role_mapping_49dec6`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPUserRoleMapping.userId", "`lcap_user_role_mapping_49dec6`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPUserRoleMapping.roleId", "`lcap_user_role_mapping_49dec6`.`role_id`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPUserRoleMapping.userName", "`lcap_user_role_mapping_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPUserRoleMapping.source", "`lcap_user_role_mapping_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPRole.id", "`lcap_role_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPRole.createdTime", "`lcap_role_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPRole.updatedTime", "`lcap_role_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPRole.createdBy", "`lcap_role_49dec6`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPRole.updatedBy", "`lcap_role_49dec6`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPRole.uuid", "`lcap_role_49dec6`.`uuid`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPRole.name", "`lcap_role_49dec6`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPRole.description", "`lcap_role_49dec6`.`description`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPRole.roleStatus", "`lcap_role_49dec6`.`role_status`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("lCAPRole.editable", "`lcap_role_49dec6`.`editable`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("id", "`lcap_user_role_mapping_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("createdTime", "`lcap_user_role_mapping_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("updatedTime", "`lcap_user_role_mapping_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("createdBy", "`lcap_user_role_mapping_49dec6`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("updatedBy", "`lcap_user_role_mapping_49dec6`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("userId", "`lcap_user_role_mapping_49dec6`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("roleId", "`lcap_user_role_mapping_49dec6`.`role_id`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("userName", "`lcap_user_role_mapping_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("source", "`lcap_user_role_mapping_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("uuid", "`lcap_role_49dec6`.`uuid`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("name", "`lcap_role_49dec6`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("description", "`lcap_role_49dec6`.`description`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("roleStatus", "`lcap_role_49dec6`.`role_status`");
        orderByParamToColumnMap.get("AnonymousStructure_D3C141F14DDB285E013F326A05141913").put("editable", "`lcap_role_49dec6`.`editable`");
    } 

    private String getTableField(String structureName, String propertyName) {
        if (null == structureName || null == propertyName || null == orderByParamToColumnMap.get(structureName) || "".equals(propertyName)) {
            return null;
        } 

        if (null == orderByParamToColumnMap.get(structureName).get(propertyName)) {
            throw new HttpCodeException(404, "排序参数{" + propertyName + "}不存在"); 
        } 

        return orderByParamToColumnMap.get(structureName).get(propertyName);
    } 

    private <T> T getObjectTableField(String structureName, T obj, List<String> fieldNames) {
        try {
            T cloneObj = Buildins.function().clone(obj); 
            for (String fieldRef : fieldNames) {
                String[] fieldNameSplit = fieldRef.split("\\."); 
                Field field = obj.getClass().getDeclaredField(fieldNameSplit[0]); 
                Object fieldObject = cloneObj; 
                for (int fieldIndex = 1; fieldIndex < fieldNameSplit.length; fieldIndex++) {
                    fieldObject = field.get(fieldObject); 
                    field = field.getType().getDeclaredField(fieldNameSplit[fieldIndex]); 
                } 
                field.set(fieldObject, getTableField(structureName, String.valueOf(field.get(fieldObject))));
            } 
            return cloneObj;
        } catch (Exception e) {
            throw new HttpCodeException("500", e); 
        } 
    } 

    public Map<String, Object> LCAPLoadUserRoleMappingTableViewValidateRestDefaultValue(Long page, Long size, String sort, String order, LCAPUserRoleMapping filter) throws Exception {
        Map<String, Object> elements = new LinkedHashMap<>();
        try {
            elements.put("page", page);
            elements.put("size", size);
            if (sort == null) {
                sort = ""; 
            } 

            elements.put("sort", sort);
            if (order == null) {
                order = ""; 
            } 

            elements.put("order", order);
            elements.put("filter", filter);
        } catch (Exception e) {
            LCAP_LOGGER.error("validate rule set rest default value error", e);
            throw e; 
        } 
        return elements;
    } 

}
