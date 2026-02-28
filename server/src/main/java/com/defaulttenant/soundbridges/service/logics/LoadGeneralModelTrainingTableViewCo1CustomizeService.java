package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundTrainingDataEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0254F93EFD7C7224A5F54E0FB3330CC6; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadGeneralModelTrainingTableViewCo1CustomizeServiceMapper; 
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
public class LoadGeneralModelTrainingTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadGeneralModelTrainingTableViewCo1CustomizeServiceMapper loadGeneralModelTrainingTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_0254F93EFD7C7224A5F54E0FB3330CC6 loadGeneralModelTrainingTableViewCo1(Long page, Long size, String sort, String order, SoundTrainingDataEntity filter) {
        AnonymousStructure_0254F93EFD7C7224A5F54E0FB3330CC6 result = new AnonymousStructure_0254F93EFD7C7224A5F54E0FB3330CC6();
        result = Buildins.function().createListPage(loadGeneralModelTrainingTableViewCo1CustomizeServiceMapper.getAnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085(filter, page, size, getTableField("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085", sort), order), loadGeneralModelTrainingTableViewCo1CustomizeServiceMapper.countAnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085(filter, page, size, getTableField("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085", sort), order).intValue(), AnonymousStructure_0254F93EFD7C7224A5F54E0FB3330CC6.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadGeneralModelTrainingTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("soundTrainingData.id", "`sound_training_data`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("soundTrainingData.createdTime", "`sound_training_data`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("soundTrainingData.updatedTime", "`sound_training_data`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("soundTrainingData.createdBy", "`sound_training_data`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("soundTrainingData.updatedBy", "`sound_training_data`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("soundTrainingData.uploadId", "`sound_training_data`.`upload_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("soundTrainingData.contentId", "`sound_training_data`.`content_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("soundTrainingData.userid", "`sound_training_data`.`userid`");
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("id", "`sound_training_data`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("createdTime", "`sound_training_data`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("updatedTime", "`sound_training_data`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("createdBy", "`sound_training_data`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("updatedBy", "`sound_training_data`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("uploadId", "`sound_training_data`.`upload_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("contentId", "`sound_training_data`.`content_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085").put("userid", "`sound_training_data`.`userid`");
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
