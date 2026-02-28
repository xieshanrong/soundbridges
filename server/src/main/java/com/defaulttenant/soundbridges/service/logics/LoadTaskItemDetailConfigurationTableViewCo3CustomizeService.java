package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskDetailConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D59B8347B77B181599B45DD94E17F5F0; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadTaskItemDetailConfigurationTableViewCo3CustomizeServiceMapper; 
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
public class LoadTaskItemDetailConfigurationTableViewCo3CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadTaskItemDetailConfigurationTableViewCo3CustomizeServiceMapper loadTaskItemDetailConfigurationTableViewCo3CustomizeServiceMapper;

    public AnonymousStructure_D59B8347B77B181599B45DD94E17F5F0 loadTaskItemDetailConfigurationTableViewCo3(Long page, Long size, String sort, String order, SoundTaskDetailConfigEntity filter) {
        AnonymousStructure_D59B8347B77B181599B45DD94E17F5F0 result = new AnonymousStructure_D59B8347B77B181599B45DD94E17F5F0();
        result = Buildins.function().createListPage(loadTaskItemDetailConfigurationTableViewCo3CustomizeServiceMapper.getAnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D(filter, page, size, getTableField("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D", sort), order), loadTaskItemDetailConfigurationTableViewCo3CustomizeServiceMapper.countAnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D(filter, page, size, getTableField("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D", sort), order).intValue(), AnonymousStructure_D59B8347B77B181599B45DD94E17F5F0.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadTaskItemDetailConfigurationTableViewCo3CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskDetailConfig.id", "`sound_task_detail_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskDetailConfig.createdTime", "`sound_task_detail_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskDetailConfig.updatedTime", "`sound_task_detail_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskDetailConfig.createdBy", "`sound_task_detail_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskDetailConfig.updatedBy", "`sound_task_detail_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskDetailConfig.activityId", "`sound_task_detail_config`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskDetailConfig.taskId", "`sound_task_detail_config`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskDetailConfig.taskText", "`sound_task_detail_config`.`task_text`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskDetailConfig.taskCode", "`sound_task_detail_config`.`task_code`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskDetailConfig.status", "`sound_task_detail_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskDetailConfig.sortOrder", "`sound_task_detail_config`.`sort_order`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskDetailConfig.type", "`sound_task_detail_config`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskDetailConfig.groupTitle", "`sound_task_detail_config`.`group_title`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.id", "`sound_task_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.createdTime", "`sound_task_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.updatedTime", "`sound_task_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.createdBy", "`sound_task_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.updatedBy", "`sound_task_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.activityId", "`sound_task_config`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.taskTitle", "`sound_task_config`.`task_title`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.subtitle", "`sound_task_config`.`subtitle`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.taskCode", "`sound_task_config`.`task_code`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.taskStatus", "`sound_task_config`.`task_status`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.sortOrder", "`sound_task_config`.`sort_order`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.promptRichText", "`sound_task_config`.`prompt_rich_text`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.isPersonal", "`sound_task_config`.`is_personal`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.pic", "`sound_task_config`.`pic`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.totalAmount", "`sound_task_config`.`total_amount`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.totalQuantity", "`sound_task_config`.`total_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.receivedQuantity", "`sound_task_config`.`received_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("soundTaskConfig.previousTaskId", "`sound_task_config`.`previous_task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("id", "`sound_task_detail_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("createdTime", "`sound_task_detail_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("updatedTime", "`sound_task_detail_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("createdBy", "`sound_task_detail_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("updatedBy", "`sound_task_detail_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("activityId", "`sound_task_detail_config`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("taskId", "`sound_task_detail_config`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("taskText", "`sound_task_detail_config`.`task_text`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("taskCode", "`sound_task_detail_config`.`task_code`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("status", "`sound_task_detail_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("sortOrder", "`sound_task_detail_config`.`sort_order`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("type", "`sound_task_detail_config`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("groupTitle", "`sound_task_detail_config`.`group_title`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("taskTitle", "`sound_task_config`.`task_title`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("subtitle", "`sound_task_config`.`subtitle`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("taskStatus", "`sound_task_config`.`task_status`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("promptRichText", "`sound_task_config`.`prompt_rich_text`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("isPersonal", "`sound_task_config`.`is_personal`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("pic", "`sound_task_config`.`pic`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("totalAmount", "`sound_task_config`.`total_amount`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("totalQuantity", "`sound_task_config`.`total_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("receivedQuantity", "`sound_task_config`.`received_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D").put("previousTaskId", "`sound_task_config`.`previous_task_id`");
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
