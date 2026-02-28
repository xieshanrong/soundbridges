package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRole; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A826EDE8B286A6BFA214E57D236F4588; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LCAPLoadRoleManagementTableViewCustomizeServiceMapper; 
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
public class LCAPLoadRoleManagementTableViewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPLoadRoleManagementTableViewCustomizeServiceMapper lCAPLoadRoleManagementTableViewCustomizeServiceMapper;

    public AnonymousStructure_A826EDE8B286A6BFA214E57D236F4588 lCAPLoadRoleManagementTableView(Long page, Long size, String sort, String order, LCAPRole filter) {
        if (sort == null) {
            sort = ""; 
        } 

        if (order == null) {
            order = ""; 
        } 

        AnonymousStructure_A826EDE8B286A6BFA214E57D236F4588 result = new AnonymousStructure_A826EDE8B286A6BFA214E57D236F4588();
        result = Buildins.function().createListPage(lCAPLoadRoleManagementTableViewCustomizeServiceMapper.getAnonymousStructure_46AD55010541A3F74DAF15343A168E9E(filter, page, size, getTableField("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E", sort), order), lCAPLoadRoleManagementTableViewCustomizeServiceMapper.countAnonymousStructure_46AD55010541A3F74DAF15343A168E9E(filter, page, size, getTableField("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E", sort), order).intValue(), AnonymousStructure_A826EDE8B286A6BFA214E57D236F4588.class); 
        return result;
    } 

    public void LCAPLoadRoleManagementTableViewValidateDefaultValue(Object ext) throws Exception {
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

    public LCAPLoadRoleManagementTableViewCustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("lCAPRole.id", "`lcap_role_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("lCAPRole.createdTime", "`lcap_role_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("lCAPRole.updatedTime", "`lcap_role_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("lCAPRole.createdBy", "`lcap_role_49dec6`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("lCAPRole.updatedBy", "`lcap_role_49dec6`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("lCAPRole.uuid", "`lcap_role_49dec6`.`uuid`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("lCAPRole.name", "`lcap_role_49dec6`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("lCAPRole.description", "`lcap_role_49dec6`.`description`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("lCAPRole.roleStatus", "`lcap_role_49dec6`.`role_status`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("lCAPRole.editable", "`lcap_role_49dec6`.`editable`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("id", "`lcap_role_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("createdTime", "`lcap_role_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("updatedTime", "`lcap_role_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("createdBy", "`lcap_role_49dec6`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("updatedBy", "`lcap_role_49dec6`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("uuid", "`lcap_role_49dec6`.`uuid`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("name", "`lcap_role_49dec6`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("description", "`lcap_role_49dec6`.`description`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("roleStatus", "`lcap_role_49dec6`.`role_status`");
        orderByParamToColumnMap.get("AnonymousStructure_46AD55010541A3F74DAF15343A168E9E").put("editable", "`lcap_role_49dec6`.`editable`");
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

    public Map<String, Object> LCAPLoadRoleManagementTableViewValidateRestDefaultValue(Long page, Long size, String sort, String order, LCAPRole filter) throws Exception {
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
