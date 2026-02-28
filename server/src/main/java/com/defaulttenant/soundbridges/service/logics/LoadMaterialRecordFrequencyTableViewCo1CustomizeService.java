package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MaterialRecordFrequencyEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7C518649CE97B71DA58430D1971A2238; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadMaterialRecordFrequencyTableViewCo1CustomizeServiceMapper; 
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
public class LoadMaterialRecordFrequencyTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadMaterialRecordFrequencyTableViewCo1CustomizeServiceMapper loadMaterialRecordFrequencyTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_7C518649CE97B71DA58430D1971A2238 loadMaterialRecordFrequencyTableViewCo1(Long page, Long size, String sort, String order, MaterialRecordFrequencyEntity filter, String categoryId) {
        Long categoryIdInt = 0L;
        AnonymousStructure_7C518649CE97B71DA58430D1971A2238 result = new AnonymousStructure_7C518649CE97B71DA58430D1971A2238();
        if (Buildins.function().hasValue(categoryId)) {
            categoryIdInt = Buildins.function().convert(categoryId, Long.class); 
        } else {
            categoryIdInt = null; 
        } 

        result = Buildins.function().createListPage(loadMaterialRecordFrequencyTableViewCo1CustomizeServiceMapper.getAnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE(filter, categoryIdInt, page, size, getTableField("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE", sort), order), loadMaterialRecordFrequencyTableViewCo1CustomizeServiceMapper.countAnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE(filter, categoryIdInt, page, size, getTableField("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE", sort), order).intValue(), AnonymousStructure_7C518649CE97B71DA58430D1971A2238.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadMaterialRecordFrequencyTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.id", "`material_record_frequency`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.createdBy", "`material_record_frequency`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.createdTime", "`material_record_frequency`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.updatedTime", "`material_record_frequency`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.materialId", "`material_record_frequency`.`material_id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.frequency", "`material_record_frequency`.`frequency`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.userId", "`material_record_frequency`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.updatedBy", "`material_record_frequency`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.recordDuration", "`material_record_frequency`.`record_duration`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.targetId", "`material_record_frequency`.`target_id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.highestScore", "`material_record_frequency`.`highest_score`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.filename", "`material_record_frequency`.`filename`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.scoreStatus", "`material_record_frequency`.`score_status`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.recognizedText", "`material_record_frequency`.`recognized_text`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.readRecordId", "`material_record_frequency`.`read_record_id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialRecordFrequency.reread", "`material_record_frequency`.`reread`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialDetail.id", "`material_detail`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialDetail.createdTime", "`material_detail`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialDetail.updatedTime", "`material_detail`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialDetail.createdBy", "`material_detail`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialDetail.updatedBy", "`material_detail`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialDetail.materialName", "`material_detail`.`material_name`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialDetail.category_id", "`material_detail`.`category_id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialDetail.content", "`material_detail`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialDetail.pinyin", "`material_detail`.`pinyin`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("id", "`material_record_frequency`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("createdBy", "`material_record_frequency`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("createdTime", "`material_record_frequency`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("updatedTime", "`material_record_frequency`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialId", "`material_record_frequency`.`material_id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("frequency", "`material_record_frequency`.`frequency`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("userId", "`material_record_frequency`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("updatedBy", "`material_record_frequency`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("recordDuration", "`material_record_frequency`.`record_duration`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("targetId", "`material_record_frequency`.`target_id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("highestScore", "`material_record_frequency`.`highest_score`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("filename", "`material_record_frequency`.`filename`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("scoreStatus", "`material_record_frequency`.`score_status`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("recognizedText", "`material_record_frequency`.`recognized_text`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("readRecordId", "`material_record_frequency`.`read_record_id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("reread", "`material_record_frequency`.`reread`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("materialName", "`material_detail`.`material_name`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("category_id", "`material_detail`.`category_id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("content", "`material_detail`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE").put("pinyin", "`material_detail`.`pinyin`");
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
