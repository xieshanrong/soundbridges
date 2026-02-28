package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundActivityEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0EA8B306DDB619CD924FECB7A29E3A00; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadActivityConfigTableViewCo2CustomizeServiceMapper; 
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
public class LoadActivityConfigTableViewCo2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadActivityConfigTableViewCo2CustomizeServiceMapper loadActivityConfigTableViewCo2CustomizeServiceMapper;

    public AnonymousStructure_0EA8B306DDB619CD924FECB7A29E3A00 loadActivityConfigTableViewCo2(Long page, Long size, String sort, String order, SoundActivityEntity filter) {
        AnonymousStructure_0EA8B306DDB619CD924FECB7A29E3A00 result = new AnonymousStructure_0EA8B306DDB619CD924FECB7A29E3A00();
        result = Buildins.function().createListPage(loadActivityConfigTableViewCo2CustomizeServiceMapper.getAnonymousStructure_209C26CB6D7D2328C933E2D41C590C32(filter, page, size, getTableField("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32", sort), order), loadActivityConfigTableViewCo2CustomizeServiceMapper.countAnonymousStructure_209C26CB6D7D2328C933E2D41C590C32(filter, page, size, getTableField("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32", sort), order).intValue(), AnonymousStructure_0EA8B306DDB619CD924FECB7A29E3A00.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadActivityConfigTableViewCo2CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.id", "`sound_activity`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.createdTime", "`sound_activity`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.updatedTime", "`sound_activity`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.createdBy", "`sound_activity`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.updatedBy", "`sound_activity`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.title", "`sound_activity`.`title`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.subtitle", "`sound_activity`.`subtitle`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.timeText", "`sound_activity`.`time_text`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.startTime", "`sound_activity`.`start_time`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.endTime", "`sound_activity`.`end_time`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.promptRichText", "`sound_activity`.`prompt_rich_text`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.status", "`sound_activity`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.endTimeText", "`sound_activity`.`end_time_text`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.url", "`sound_activity`.`url`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.registrationEndTime", "`sound_activity`.`registration_end_time`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.registrationStartTime", "`sound_activity`.`registration_start_time`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.eventPrivacyPolicy", "`sound_activity`.`event_privacy_policy`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("soundActivity.whitelistEnabled", "`sound_activity`.`whitelist_enabled`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("id", "`sound_activity`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("createdTime", "`sound_activity`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("updatedTime", "`sound_activity`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("createdBy", "`sound_activity`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("updatedBy", "`sound_activity`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("title", "`sound_activity`.`title`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("subtitle", "`sound_activity`.`subtitle`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("timeText", "`sound_activity`.`time_text`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("startTime", "`sound_activity`.`start_time`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("endTime", "`sound_activity`.`end_time`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("promptRichText", "`sound_activity`.`prompt_rich_text`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("status", "`sound_activity`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("endTimeText", "`sound_activity`.`end_time_text`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("url", "`sound_activity`.`url`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("registrationEndTime", "`sound_activity`.`registration_end_time`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("registrationStartTime", "`sound_activity`.`registration_start_time`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("eventPrivacyPolicy", "`sound_activity`.`event_privacy_policy`");
        orderByParamToColumnMap.get("AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32").put("whitelistEnabled", "`sound_activity`.`whitelist_enabled`");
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
