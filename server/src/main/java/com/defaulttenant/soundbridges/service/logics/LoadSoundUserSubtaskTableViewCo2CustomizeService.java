package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundUserSubtaskEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_789EC9B0B3D34D6F809009BF88F6ED09; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadSoundUserSubtaskTableViewCo2CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.lang.reflect.Field; 
import java.time.ZonedDateTime; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadSoundUserSubtaskTableViewCo2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadSoundUserSubtaskTableViewCo2CustomizeServiceMapper loadSoundUserSubtaskTableViewCo2CustomizeServiceMapper;

    public AnonymousStructure_789EC9B0B3D34D6F809009BF88F6ED09 loadSoundUserSubtaskTableViewCo2(Long page, Long size, String sort, String order, SoundUserSubtaskEntity filter, ZonedDateTime endTime, ZonedDateTime startTime) {
        AnonymousStructure_789EC9B0B3D34D6F809009BF88F6ED09 result = new AnonymousStructure_789EC9B0B3D34D6F809009BF88F6ED09();
        result = Buildins.function().createListPage(loadSoundUserSubtaskTableViewCo2CustomizeServiceMapper.getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(filter, page, size, startTime, endTime, getTableField("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4", sort), order), loadSoundUserSubtaskTableViewCo2CustomizeServiceMapper.countAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(filter, page, size, startTime, endTime, getTableField("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4", sort), order).intValue(), AnonymousStructure_789EC9B0B3D34D6F809009BF88F6ED09.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadSoundUserSubtaskTableViewCo2CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("soundUserSubtask.id", "`sound_user_subtask`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("soundUserSubtask.createdTime", "`sound_user_subtask`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("soundUserSubtask.updatedTime", "`sound_user_subtask`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("soundUserSubtask.createdBy", "`sound_user_subtask`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("soundUserSubtask.updatedBy", "`sound_user_subtask`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("soundUserSubtask.userId", "`sound_user_subtask`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("soundUserSubtask.taskId", "`sound_user_subtask`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("soundUserSubtask.status", "`sound_user_subtask`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("soundUserSubtask.materialConfigId", "`sound_user_subtask`.`material_config_id`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("soundUserSubtask.materialId", "`sound_user_subtask`.`material_id`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("id", "`sound_user_subtask`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("createdTime", "`sound_user_subtask`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("updatedTime", "`sound_user_subtask`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("createdBy", "`sound_user_subtask`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("updatedBy", "`sound_user_subtask`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("userId", "`sound_user_subtask`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("taskId", "`sound_user_subtask`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("status", "`sound_user_subtask`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("materialConfigId", "`sound_user_subtask`.`material_config_id`");
        orderByParamToColumnMap.get("AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4").put("materialId", "`sound_user_subtask`.`material_id`");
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
