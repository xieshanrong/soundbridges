package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.HashMap; 
import com.defaulttenant.soundbridges.repository.LoadSelfDirectedPracticeConfigTableView_1CustomizeServiceMapper; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import java.util.Map; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B0D886A84044E6C452D87B1EA269B3E1; 
import org.slf4j.Logger; 
import java.lang.reflect.Field; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.domain.entities.SelfDirectedPracticeConfigEntity; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LoadSelfDirectedPracticeConfigTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadSelfDirectedPracticeConfigTableView_1CustomizeServiceMapper loadSelfDirectedPracticeConfigTableView_1CustomizeServiceMapper;

    public AnonymousStructure_B0D886A84044E6C452D87B1EA269B3E1 loadSelfDirectedPracticeConfigTableView_1(Long page, Long size, String sort, String order, SelfDirectedPracticeConfigEntity filter) {
        AnonymousStructure_B0D886A84044E6C452D87B1EA269B3E1 result = new AnonymousStructure_B0D886A84044E6C452D87B1EA269B3E1();
        result = CommonFunctionUtil.createListPage(loadSelfDirectedPracticeConfigTableView_1CustomizeServiceMapper.getAnonymousStructure_D457FC1418209B77ECBF475BCAD4F421(filter, page, size, getTableField("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421", sort), order), loadSelfDirectedPracticeConfigTableView_1CustomizeServiceMapper.countAnonymousStructure_D457FC1418209B77ECBF475BCAD4F421(filter, page, size, getTableField("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421", sort), order).intValue(), AnonymousStructure_B0D886A84044E6C452D87B1EA269B3E1.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadSelfDirectedPracticeConfigTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("selfDirectedPracticeConfig.id", "`self_directed_practice_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("selfDirectedPracticeConfig.createdTime", "`self_directed_practice_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("selfDirectedPracticeConfig.updatedTime", "`self_directed_practice_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("selfDirectedPracticeConfig.createdBy", "`self_directed_practice_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("selfDirectedPracticeConfig.updatedBy", "`self_directed_practice_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("selfDirectedPracticeConfig.type", "`self_directed_practice_config`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("selfDirectedPracticeConfig.name", "`self_directed_practice_config`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("selfDirectedPracticeConfig.pinyin", "`self_directed_practice_config`.`pinyin`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("selfDirectedPracticeConfig.feedback", "`self_directed_practice_config`.`feedback`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("selfDirectedPracticeConfig.picUrl", "`self_directed_practice_config`.`pic_url`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("selfDirectedPracticeConfig.score", "`self_directed_practice_config`.`score`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("selfDirectedPracticeConfig.status", "`self_directed_practice_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("selfDirectedPracticeConfig.phraseType", "`self_directed_practice_config`.`phrase_type`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("id", "`self_directed_practice_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("createdTime", "`self_directed_practice_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("updatedTime", "`self_directed_practice_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("createdBy", "`self_directed_practice_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("updatedBy", "`self_directed_practice_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("type", "`self_directed_practice_config`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("name", "`self_directed_practice_config`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("pinyin", "`self_directed_practice_config`.`pinyin`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("feedback", "`self_directed_practice_config`.`feedback`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("picUrl", "`self_directed_practice_config`.`pic_url`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("score", "`self_directed_practice_config`.`score`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("status", "`self_directed_practice_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421").put("phraseType", "`self_directed_practice_config`.`phrase_type`");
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
            T cloneObj = CommonFunctionUtil.clone(obj); 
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
