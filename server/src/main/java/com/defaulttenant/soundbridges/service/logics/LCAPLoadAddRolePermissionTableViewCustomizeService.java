package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_11D41AC9F109E288F56A994747CB1159; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LCAPLoadAddRolePermissionTableViewCustomizeServiceMapper; 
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
public class LCAPLoadAddRolePermissionTableViewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPLoadAddRolePermissionTableViewCustomizeServiceMapper lCAPLoadAddRolePermissionTableViewCustomizeServiceMapper;

    public AnonymousStructure_11D41AC9F109E288F56A994747CB1159 lCAPLoadAddRolePermissionTableView(Long page, Long size, String sort, String order, List<Long> permissionIdList, Long roleId) {
        if (sort == null) {
            sort = ""; 
        } 

        if (order == null) {
            order = ""; 
        } 

        AnonymousStructure_11D41AC9F109E288F56A994747CB1159 result = new AnonymousStructure_11D41AC9F109E288F56A994747CB1159();
        permissionIdList = Buildins.function().listTransform(lCAPLoadAddRolePermissionTableViewCustomizeServiceMapper.getAnonymousStructure_F6A40F0B7DE52A99229CC213679B1A67(roleId), (item) -> item.lCAPPermission.id); 
        result = Buildins.function().createListPage(lCAPLoadAddRolePermissionTableViewCustomizeServiceMapper.getAnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895(permissionIdList, page, size, getTableField("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895", sort), order), lCAPLoadAddRolePermissionTableViewCustomizeServiceMapper.countAnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895(permissionIdList, page, size, getTableField("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895", sort), order).intValue(), AnonymousStructure_11D41AC9F109E288F56A994747CB1159.class); 
        return result;
    } 

    public void LCAPLoadAddRolePermissionTableViewValidateDefaultValue(Object ext) throws Exception {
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

    public LCAPLoadAddRolePermissionTableViewCustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("lCAPPermission.id", "`lcap_permission_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("lCAPPermission.createdTime", "`lcap_permission_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("lCAPPermission.updatedTime", "`lcap_permission_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("lCAPPermission.createdBy", "`lcap_permission_49dec6`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("lCAPPermission.updatedBy", "`lcap_permission_49dec6`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("lCAPPermission.uuid", "`lcap_permission_49dec6`.`uuid`");
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("lCAPPermission.name", "`lcap_permission_49dec6`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("lCAPPermission.description", "`lcap_permission_49dec6`.`description`");
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("id", "`lcap_permission_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("createdTime", "`lcap_permission_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("updatedTime", "`lcap_permission_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("createdBy", "`lcap_permission_49dec6`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("updatedBy", "`lcap_permission_49dec6`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("uuid", "`lcap_permission_49dec6`.`uuid`");
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("name", "`lcap_permission_49dec6`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895").put("description", "`lcap_permission_49dec6`.`description`");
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

    public Map<String, Object> LCAPLoadAddRolePermissionTableViewValidateRestDefaultValue(Long page, Long size, String sort, String order, List<Long> permissionIdList, Long roleId) throws Exception {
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
            elements.put("permissionIdList", permissionIdList);
            elements.put("roleId", roleId);
        } catch (Exception e) {
            LCAP_LOGGER.error("validate rule set rest default value error", e);
            throw e; 
        } 
        return elements;
    } 

}
