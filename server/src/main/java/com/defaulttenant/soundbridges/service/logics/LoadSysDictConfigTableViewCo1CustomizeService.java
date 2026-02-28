package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SysDictGroupEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F4E4C1787EF5F5FD83F0C039AEB32302; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadSysDictConfigTableViewCo1CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.lang.reflect.Field; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadSysDictConfigTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadSysDictConfigTableViewCo1CustomizeServiceMapper loadSysDictConfigTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_F4E4C1787EF5F5FD83F0C039AEB32302 loadSysDictConfigTableViewCo1(Long page, Long size, String sort, String order, SysDictGroupEntity filter) {
        AnonymousStructure_F4E4C1787EF5F5FD83F0C039AEB32302 result = new AnonymousStructure_F4E4C1787EF5F5FD83F0C039AEB32302();
        result = Buildins.function().createListPage(loadSysDictConfigTableViewCo1CustomizeServiceMapper.getAnonymousStructure_581F4B07E48163B810A540AA11794EA5(filter, page, size, getTableField("AnonymousStructure_581F4B07E48163B810A540AA11794EA5", sort), order), loadSysDictConfigTableViewCo1CustomizeServiceMapper.countAnonymousStructure_581F4B07E48163B810A540AA11794EA5(filter, page, size, getTableField("AnonymousStructure_581F4B07E48163B810A540AA11794EA5", sort), order).intValue(), AnonymousStructure_F4E4C1787EF5F5FD83F0C039AEB32302.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadSysDictConfigTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_581F4B07E48163B810A540AA11794EA5", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("sysDictGroup.id", "`sys_dict_group`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("sysDictGroup.createdTime", "`sys_dict_group`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("sysDictGroup.updatedTime", "`sys_dict_group`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("sysDictGroup.createdBy", "`sys_dict_group`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("sysDictGroup.updatedBy", "`sys_dict_group`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("sysDictGroup.userId", "`sys_dict_group`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("sysDictGroup.dictGroupCode", "`sys_dict_group`.`dict_group_code`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("sysDictGroup.dictGroupName", "`sys_dict_group`.`dict_group_name`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("sysDictGroup.dictGroupRemark", "`sys_dict_group`.`dict_group_remark`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("sysDictGroup.dictGroupType", "`sys_dict_group`.`dict_group_type`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("id", "`sys_dict_group`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("createdTime", "`sys_dict_group`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("updatedTime", "`sys_dict_group`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("createdBy", "`sys_dict_group`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("updatedBy", "`sys_dict_group`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("userId", "`sys_dict_group`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("dictGroupCode", "`sys_dict_group`.`dict_group_code`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("dictGroupName", "`sys_dict_group`.`dict_group_name`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("dictGroupRemark", "`sys_dict_group`.`dict_group_remark`");
        orderByParamToColumnMap.get("AnonymousStructure_581F4B07E48163B810A540AA11794EA5").put("dictGroupType", "`sys_dict_group`.`dict_group_type`");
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

}
