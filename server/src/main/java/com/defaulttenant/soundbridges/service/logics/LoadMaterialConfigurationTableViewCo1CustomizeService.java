package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundMaterialConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_765D27381F82AFFB78286B42E3081293; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadMaterialConfigurationTableViewCo1CustomizeServiceMapper; 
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
public class LoadMaterialConfigurationTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadMaterialConfigurationTableViewCo1CustomizeServiceMapper loadMaterialConfigurationTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_765D27381F82AFFB78286B42E3081293 loadMaterialConfigurationTableViewCo1(Long page, Long size, String sort, String order, SoundMaterialConfigEntity filter) {
        AnonymousStructure_765D27381F82AFFB78286B42E3081293 result = new AnonymousStructure_765D27381F82AFFB78286B42E3081293();
        result = Buildins.function().createListPage(loadMaterialConfigurationTableViewCo1CustomizeServiceMapper.getAnonymousStructure_86D01A496516582F6D2FA6095787E8B4(filter, page, size, getTableField("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4", sort), order), loadMaterialConfigurationTableViewCo1CustomizeServiceMapper.countAnonymousStructure_86D01A496516582F6D2FA6095787E8B4(filter, page, size, getTableField("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4", sort), order).intValue(), AnonymousStructure_765D27381F82AFFB78286B42E3081293.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadMaterialConfigurationTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.id", "`sound_material_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.createdTime", "`sound_material_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.updatedTime", "`sound_material_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.createdBy", "`sound_material_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.updatedBy", "`sound_material_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.activityId", "`sound_material_config`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.taskId", "`sound_material_config`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.status", "`sound_material_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.rewardAmount", "`sound_material_config`.`reward_amount`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.aeaProdName", "`sound_material_config`.`aea_prod_name`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.quantity", "`sound_material_config`.`quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.userId", "`sound_material_config`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.materialName", "`sound_material_config`.`material_name`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.materialPic", "`sound_material_config`.`material_pic`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.remainingQuantity", "`sound_material_config`.`remaining_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.activityResourceAllocationId", "`sound_material_config`.`activity_resource_allocation_id`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.issuedQuantity", "`sound_material_config`.`issued_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.sortOrder", "`sound_material_config`.`sort_order`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.displayAmount", "`sound_material_config`.`display_amount`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.claimTimes", "`sound_material_config`.`claim_times`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.subName", "`sound_material_config`.`sub_name`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundMaterialConfig.version", "`sound_material_config`.`version`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.id", "`sound_task_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.createdTime", "`sound_task_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.updatedTime", "`sound_task_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.createdBy", "`sound_task_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.updatedBy", "`sound_task_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.activityId", "`sound_task_config`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.taskTitle", "`sound_task_config`.`task_title`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.subtitle", "`sound_task_config`.`subtitle`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.taskCode", "`sound_task_config`.`task_code`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.taskStatus", "`sound_task_config`.`task_status`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.sortOrder", "`sound_task_config`.`sort_order`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.promptRichText", "`sound_task_config`.`prompt_rich_text`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.isPersonal", "`sound_task_config`.`is_personal`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.pic", "`sound_task_config`.`pic`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.totalAmount", "`sound_task_config`.`total_amount`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.totalQuantity", "`sound_task_config`.`total_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.receivedQuantity", "`sound_task_config`.`received_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("soundTaskConfig.previousTaskId", "`sound_task_config`.`previous_task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("id", "`sound_material_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("createdTime", "`sound_material_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("updatedTime", "`sound_material_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("createdBy", "`sound_material_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("updatedBy", "`sound_material_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("activityId", "`sound_material_config`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("taskId", "`sound_material_config`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("status", "`sound_material_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("rewardAmount", "`sound_material_config`.`reward_amount`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("aeaProdName", "`sound_material_config`.`aea_prod_name`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("quantity", "`sound_material_config`.`quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("userId", "`sound_material_config`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("materialName", "`sound_material_config`.`material_name`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("materialPic", "`sound_material_config`.`material_pic`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("remainingQuantity", "`sound_material_config`.`remaining_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("activityResourceAllocationId", "`sound_material_config`.`activity_resource_allocation_id`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("issuedQuantity", "`sound_material_config`.`issued_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("sortOrder", "`sound_material_config`.`sort_order`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("displayAmount", "`sound_material_config`.`display_amount`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("claimTimes", "`sound_material_config`.`claim_times`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("subName", "`sound_material_config`.`sub_name`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("version", "`sound_material_config`.`version`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("taskTitle", "`sound_task_config`.`task_title`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("subtitle", "`sound_task_config`.`subtitle`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("taskCode", "`sound_task_config`.`task_code`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("taskStatus", "`sound_task_config`.`task_status`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("promptRichText", "`sound_task_config`.`prompt_rich_text`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("isPersonal", "`sound_task_config`.`is_personal`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("pic", "`sound_task_config`.`pic`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("totalAmount", "`sound_task_config`.`total_amount`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("totalQuantity", "`sound_task_config`.`total_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("receivedQuantity", "`sound_task_config`.`received_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_86D01A496516582F6D2FA6095787E8B4").put("previousTaskId", "`sound_task_config`.`previous_task_id`");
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
