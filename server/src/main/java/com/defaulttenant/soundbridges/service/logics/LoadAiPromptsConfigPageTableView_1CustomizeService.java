package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.AiPromptsConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4DBC0B1DA6DD17C3D36789CA1730E5B7; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadAiPromptsConfigPageTableView_1CustomizeServiceMapper; 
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
public class LoadAiPromptsConfigPageTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadAiPromptsConfigPageTableView_1CustomizeServiceMapper loadAiPromptsConfigPageTableView_1CustomizeServiceMapper;

    public AnonymousStructure_4DBC0B1DA6DD17C3D36789CA1730E5B7 loadAiPromptsConfigPageTableView_1(Long page, Long size, String sort, String order, AiPromptsConfigEntity filter) {
        AnonymousStructure_4DBC0B1DA6DD17C3D36789CA1730E5B7 result = new AnonymousStructure_4DBC0B1DA6DD17C3D36789CA1730E5B7();
        result = Buildins.function().createListPage(loadAiPromptsConfigPageTableView_1CustomizeServiceMapper.getAnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2(filter, page, size, getTableField("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2", sort), order), loadAiPromptsConfigPageTableView_1CustomizeServiceMapper.countAnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2(filter, page, size, getTableField("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2", sort), order).intValue(), AnonymousStructure_4DBC0B1DA6DD17C3D36789CA1730E5B7.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadAiPromptsConfigPageTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2").put("aiPromptsConfig.id", "`ai_prompts_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2").put("aiPromptsConfig.createdTime", "`ai_prompts_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2").put("aiPromptsConfig.updatedTime", "`ai_prompts_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2").put("aiPromptsConfig.createdBy", "`ai_prompts_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2").put("aiPromptsConfig.updatedBy", "`ai_prompts_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2").put("aiPromptsConfig.questions", "`ai_prompts_config`.`questions`");
        orderByParamToColumnMap.get("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2").put("aiPromptsConfig.prompts", "`ai_prompts_config`.`prompts`");
        orderByParamToColumnMap.get("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2").put("id", "`ai_prompts_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2").put("createdTime", "`ai_prompts_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2").put("updatedTime", "`ai_prompts_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2").put("createdBy", "`ai_prompts_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2").put("updatedBy", "`ai_prompts_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2").put("questions", "`ai_prompts_config`.`questions`");
        orderByParamToColumnMap.get("AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2").put("prompts", "`ai_prompts_config`.`prompts`");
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
