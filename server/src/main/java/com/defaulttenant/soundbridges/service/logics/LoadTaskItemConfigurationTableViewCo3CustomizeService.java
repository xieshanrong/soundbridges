package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1D0DC2D907E92A21BCAF55F916435398; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadTaskItemConfigurationTableViewCo3CustomizeServiceMapper; 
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
public class LoadTaskItemConfigurationTableViewCo3CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadTaskItemConfigurationTableViewCo3CustomizeServiceMapper loadTaskItemConfigurationTableViewCo3CustomizeServiceMapper;

    public AnonymousStructure_1D0DC2D907E92A21BCAF55F916435398 loadTaskItemConfigurationTableViewCo3(Long page, Long size, String sort, String order, SoundTaskConfigEntity filter) {
        AnonymousStructure_1D0DC2D907E92A21BCAF55F916435398 result = new AnonymousStructure_1D0DC2D907E92A21BCAF55F916435398();
        result = Buildins.function().createListPage(loadTaskItemConfigurationTableViewCo3CustomizeServiceMapper.getAnonymousStructure_21F562AD3D004ACD4863B219F4F403C8(filter, page, size, getTableField("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8", sort), order), loadTaskItemConfigurationTableViewCo3CustomizeServiceMapper.countAnonymousStructure_21F562AD3D004ACD4863B219F4F403C8(filter, page, size, getTableField("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8", sort), order).intValue(), AnonymousStructure_1D0DC2D907E92A21BCAF55F916435398.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadTaskItemConfigurationTableViewCo3CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.id", "`sound_task_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.createdTime", "`sound_task_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.updatedTime", "`sound_task_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.createdBy", "`sound_task_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.updatedBy", "`sound_task_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.activityId", "`sound_task_config`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.taskTitle", "`sound_task_config`.`task_title`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.subtitle", "`sound_task_config`.`subtitle`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.taskCode", "`sound_task_config`.`task_code`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.taskStatus", "`sound_task_config`.`task_status`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.sortOrder", "`sound_task_config`.`sort_order`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.promptRichText", "`sound_task_config`.`prompt_rich_text`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.isPersonal", "`sound_task_config`.`is_personal`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.pic", "`sound_task_config`.`pic`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.totalAmount", "`sound_task_config`.`total_amount`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.totalQuantity", "`sound_task_config`.`total_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.receivedQuantity", "`sound_task_config`.`received_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundTaskConfig.previousTaskId", "`sound_task_config`.`previous_task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.id", "`sound_activity`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.createdTime", "`sound_activity`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.updatedTime", "`sound_activity`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.createdBy", "`sound_activity`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.updatedBy", "`sound_activity`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.title", "`sound_activity`.`title`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.subtitle", "`sound_activity`.`subtitle`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.timeText", "`sound_activity`.`time_text`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.startTime", "`sound_activity`.`start_time`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.endTime", "`sound_activity`.`end_time`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.promptRichText", "`sound_activity`.`prompt_rich_text`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.status", "`sound_activity`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.endTimeText", "`sound_activity`.`end_time_text`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.url", "`sound_activity`.`url`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.registrationEndTime", "`sound_activity`.`registration_end_time`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.registrationStartTime", "`sound_activity`.`registration_start_time`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.eventPrivacyPolicy", "`sound_activity`.`event_privacy_policy`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("soundActivity.whitelistEnabled", "`sound_activity`.`whitelist_enabled`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("id", "`sound_task_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("createdTime", "`sound_task_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("updatedTime", "`sound_task_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("createdBy", "`sound_task_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("updatedBy", "`sound_task_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("activityId", "`sound_task_config`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("taskTitle", "`sound_task_config`.`task_title`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("subtitle", "`sound_task_config`.`subtitle`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("taskCode", "`sound_task_config`.`task_code`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("taskStatus", "`sound_task_config`.`task_status`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("sortOrder", "`sound_task_config`.`sort_order`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("promptRichText", "`sound_task_config`.`prompt_rich_text`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("isPersonal", "`sound_task_config`.`is_personal`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("pic", "`sound_task_config`.`pic`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("totalAmount", "`sound_task_config`.`total_amount`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("totalQuantity", "`sound_task_config`.`total_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("receivedQuantity", "`sound_task_config`.`received_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("previousTaskId", "`sound_task_config`.`previous_task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("title", "`sound_activity`.`title`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("timeText", "`sound_activity`.`time_text`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("startTime", "`sound_activity`.`start_time`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("endTime", "`sound_activity`.`end_time`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("status", "`sound_activity`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("endTimeText", "`sound_activity`.`end_time_text`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("url", "`sound_activity`.`url`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("registrationEndTime", "`sound_activity`.`registration_end_time`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("registrationStartTime", "`sound_activity`.`registration_start_time`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("eventPrivacyPolicy", "`sound_activity`.`event_privacy_policy`");
        orderByParamToColumnMap.get("AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8").put("whitelistEnabled", "`sound_activity`.`whitelist_enabled`");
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
