package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundActivityWhitelistEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D6378388D9F5E1F7657F0F7B8951D84E; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadActivityWhitelistTableViewCo1CustomizeServiceMapper; 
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
public class LoadActivityWhitelistTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadActivityWhitelistTableViewCo1CustomizeServiceMapper loadActivityWhitelistTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_D6378388D9F5E1F7657F0F7B8951D84E loadActivityWhitelistTableViewCo1(Long page, Long size, String sort, String order, SoundActivityWhitelistEntity filter) {
        AnonymousStructure_D6378388D9F5E1F7657F0F7B8951D84E result = new AnonymousStructure_D6378388D9F5E1F7657F0F7B8951D84E();
        result = Buildins.function().createListPage(loadActivityWhitelistTableViewCo1CustomizeServiceMapper.getAnonymousStructure_003DD2C861094519784E497195EE1E2A(filter, page, size, getTableField("AnonymousStructure_003DD2C861094519784E497195EE1E2A", sort), order), loadActivityWhitelistTableViewCo1CustomizeServiceMapper.countAnonymousStructure_003DD2C861094519784E497195EE1E2A(filter, page, size, getTableField("AnonymousStructure_003DD2C861094519784E497195EE1E2A", sort), order).intValue(), AnonymousStructure_D6378388D9F5E1F7657F0F7B8951D84E.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadActivityWhitelistTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_003DD2C861094519784E497195EE1E2A", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_003DD2C861094519784E497195EE1E2A").put("soundActivityWhitelist.id", "`sound_activity_whitelist`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_003DD2C861094519784E497195EE1E2A").put("soundActivityWhitelist.createdTime", "`sound_activity_whitelist`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_003DD2C861094519784E497195EE1E2A").put("soundActivityWhitelist.updatedTime", "`sound_activity_whitelist`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_003DD2C861094519784E497195EE1E2A").put("soundActivityWhitelist.createdBy", "`sound_activity_whitelist`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_003DD2C861094519784E497195EE1E2A").put("soundActivityWhitelist.updatedBy", "`sound_activity_whitelist`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_003DD2C861094519784E497195EE1E2A").put("soundActivityWhitelist.activityId", "`sound_activity_whitelist`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_003DD2C861094519784E497195EE1E2A").put("soundActivityWhitelist.phoneNumber", "`sound_activity_whitelist`.`phone_number`");
        orderByParamToColumnMap.get("AnonymousStructure_003DD2C861094519784E497195EE1E2A").put("id", "`sound_activity_whitelist`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_003DD2C861094519784E497195EE1E2A").put("createdTime", "`sound_activity_whitelist`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_003DD2C861094519784E497195EE1E2A").put("updatedTime", "`sound_activity_whitelist`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_003DD2C861094519784E497195EE1E2A").put("createdBy", "`sound_activity_whitelist`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_003DD2C861094519784E497195EE1E2A").put("updatedBy", "`sound_activity_whitelist`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_003DD2C861094519784E497195EE1E2A").put("activityId", "`sound_activity_whitelist`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_003DD2C861094519784E497195EE1E2A").put("phoneNumber", "`sound_activity_whitelist`.`phone_number`");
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
