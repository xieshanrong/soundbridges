package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SysDictItemEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_346B847EB3F9BCFF25D9AA6FBB73C3E6; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadSysDictConfigTableViewCo2CustomizeServiceMapper; 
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
public class LoadSysDictConfigTableViewCo2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadSysDictConfigTableViewCo2CustomizeServiceMapper loadSysDictConfigTableViewCo2CustomizeServiceMapper;

    public AnonymousStructure_346B847EB3F9BCFF25D9AA6FBB73C3E6 loadSysDictConfigTableViewCo2(Long page, Long size, String sort, String order, SysDictItemEntity filter) {
        AnonymousStructure_346B847EB3F9BCFF25D9AA6FBB73C3E6 result = new AnonymousStructure_346B847EB3F9BCFF25D9AA6FBB73C3E6();
        result = Buildins.function().createListPage(loadSysDictConfigTableViewCo2CustomizeServiceMapper.getAnonymousStructure_482F97A943F24B2926689AD6BE14797A(filter, page, size, getTableField("AnonymousStructure_482F97A943F24B2926689AD6BE14797A", sort), order), loadSysDictConfigTableViewCo2CustomizeServiceMapper.countAnonymousStructure_482F97A943F24B2926689AD6BE14797A(filter, page, size, getTableField("AnonymousStructure_482F97A943F24B2926689AD6BE14797A", sort), order).intValue(), AnonymousStructure_346B847EB3F9BCFF25D9AA6FBB73C3E6.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadSysDictConfigTableViewCo2CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_482F97A943F24B2926689AD6BE14797A", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("sysDictItem.id", "`sys_dict_item`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("sysDictItem.createdTime", "`sys_dict_item`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("sysDictItem.updatedTime", "`sys_dict_item`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("sysDictItem.createdBy", "`sys_dict_item`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("sysDictItem.updatedBy", "`sys_dict_item`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("sysDictItem.userId", "`sys_dict_item`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("sysDictItem.dictGroupId", "`sys_dict_item`.`dict_group_id`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("sysDictItem.dict_code", "`sys_dict_item`.`dict_code`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("sysDictItem.dict_value", "`sys_dict_item`.`dict_value`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("sysDictItem.dict_remark", "`sys_dict_item`.`dict_remark`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("sysDictItem.sort", "`sys_dict_item`.`sort`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("id", "`sys_dict_item`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("createdTime", "`sys_dict_item`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("updatedTime", "`sys_dict_item`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("createdBy", "`sys_dict_item`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("updatedBy", "`sys_dict_item`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("userId", "`sys_dict_item`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("dictGroupId", "`sys_dict_item`.`dict_group_id`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("dict_code", "`sys_dict_item`.`dict_code`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("dict_value", "`sys_dict_item`.`dict_value`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("dict_remark", "`sys_dict_item`.`dict_remark`");
        orderByParamToColumnMap.get("AnonymousStructure_482F97A943F24B2926689AD6BE14797A").put("sort", "`sys_dict_item`.`sort`");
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
