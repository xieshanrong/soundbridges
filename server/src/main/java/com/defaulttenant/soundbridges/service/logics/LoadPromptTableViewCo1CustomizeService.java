package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskDetailConfigEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ConfigTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8FCC06F8D48293683F65147AB7BA31F4; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadPromptTableViewCo1CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.lang.reflect.Field; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadPromptTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadPromptTableViewCo1CustomizeServiceMapper loadPromptTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_8FCC06F8D48293683F65147AB7BA31F4 loadPromptTableViewCo1(Long page, Long size, String sort, String order, SoundTaskDetailConfigEntity filter) {
        List<ConfigTypeEnum> list = new ArrayList<>();
        AnonymousStructure_8FCC06F8D48293683F65147AB7BA31F4 result = new AnonymousStructure_8FCC06F8D48293683F65147AB7BA31F4();
        if (Buildins.function().hasValue(filter.type)) {
            Buildins.function().add(list, filter.type);
        } else {
            Buildins.function().add(list, ConfigTypeEnum.FIELD_1);
            Buildins.function().add(list, ConfigTypeEnum.FIELD_2);
        } 

        result = Buildins.function().createListPage(loadPromptTableViewCo1CustomizeServiceMapper.getAnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991(filter, page, size, getTableField("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991", sort), list, order), loadPromptTableViewCo1CustomizeServiceMapper.countAnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991(filter, page, size, getTableField("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991", sort), list, order).intValue(), AnonymousStructure_8FCC06F8D48293683F65147AB7BA31F4.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadPromptTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("soundTaskDetailConfig.id", "`sound_task_detail_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("soundTaskDetailConfig.createdTime", "`sound_task_detail_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("soundTaskDetailConfig.updatedTime", "`sound_task_detail_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("soundTaskDetailConfig.createdBy", "`sound_task_detail_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("soundTaskDetailConfig.updatedBy", "`sound_task_detail_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("soundTaskDetailConfig.activityId", "`sound_task_detail_config`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("soundTaskDetailConfig.taskId", "`sound_task_detail_config`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("soundTaskDetailConfig.taskText", "`sound_task_detail_config`.`task_text`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("soundTaskDetailConfig.taskCode", "`sound_task_detail_config`.`task_code`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("soundTaskDetailConfig.status", "`sound_task_detail_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("soundTaskDetailConfig.sortOrder", "`sound_task_detail_config`.`sort_order`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("soundTaskDetailConfig.type", "`sound_task_detail_config`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("soundTaskDetailConfig.groupTitle", "`sound_task_detail_config`.`group_title`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("id", "`sound_task_detail_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("createdTime", "`sound_task_detail_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("updatedTime", "`sound_task_detail_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("createdBy", "`sound_task_detail_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("updatedBy", "`sound_task_detail_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("activityId", "`sound_task_detail_config`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("taskId", "`sound_task_detail_config`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("taskText", "`sound_task_detail_config`.`task_text`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("taskCode", "`sound_task_detail_config`.`task_code`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("status", "`sound_task_detail_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("sortOrder", "`sound_task_detail_config`.`sort_order`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("type", "`sound_task_detail_config`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991").put("groupTitle", "`sound_task_detail_config`.`group_title`");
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
