package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundGeneralModelEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_001955AFCFE2B684C40D44F28A8F4228; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadGeneralModelTableViewCo1CustomizeServiceMapper; 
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
public class LoadGeneralModelTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadGeneralModelTableViewCo1CustomizeServiceMapper loadGeneralModelTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_001955AFCFE2B684C40D44F28A8F4228 loadGeneralModelTableViewCo1(Long page, Long size, String sort, String order, SoundGeneralModelEntity filter) {
        AnonymousStructure_001955AFCFE2B684C40D44F28A8F4228 result = new AnonymousStructure_001955AFCFE2B684C40D44F28A8F4228();
        result = Buildins.function().createListPage(loadGeneralModelTableViewCo1CustomizeServiceMapper.getAnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6(filter, page, size, getTableField("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6", sort), order), loadGeneralModelTableViewCo1CustomizeServiceMapper.countAnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6(filter, page, size, getTableField("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6", sort), order).intValue(), AnonymousStructure_001955AFCFE2B684C40D44F28A8F4228.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadGeneralModelTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("soundGeneralModel.id", "`sound_general_model`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("soundGeneralModel.createdTime", "`sound_general_model`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("soundGeneralModel.updatedTime", "`sound_general_model`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("soundGeneralModel.createdBy", "`sound_general_model`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("soundGeneralModel.updatedBy", "`sound_general_model`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("soundGeneralModel.taskId", "`sound_general_model`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("soundGeneralModel.modelId", "`sound_general_model`.`model_id`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("soundGeneralModel.name", "`sound_general_model`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("soundGeneralModel.finishTime", "`sound_general_model`.`finish_time`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("soundGeneralModel.wer", "`sound_general_model`.`wer`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("id", "`sound_general_model`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("createdTime", "`sound_general_model`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("updatedTime", "`sound_general_model`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("createdBy", "`sound_general_model`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("updatedBy", "`sound_general_model`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("taskId", "`sound_general_model`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("modelId", "`sound_general_model`.`model_id`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("name", "`sound_general_model`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("finishTime", "`sound_general_model`.`finish_time`");
        orderByParamToColumnMap.get("AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6").put("wer", "`sound_general_model`.`wer`");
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
