package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.Self_directedPracticeRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_54CB504C0867004E07C5D028C0BF1C59; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadSelf_directedPracticeRecordTableView_jC_2CustomizeServiceMapper; 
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
public class LoadSelf_directedPracticeRecordTableView_jC_2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadSelf_directedPracticeRecordTableView_jC_2CustomizeServiceMapper loadSelf_directedPracticeRecordTableView_jC_2CustomizeServiceMapper;

    public AnonymousStructure_54CB504C0867004E07C5D028C0BF1C59 loadSelf_directedPracticeRecordTableView_jC_2(Long page, Long size, String sort, String order, Self_directedPracticeRecordEntity filter) {
        AnonymousStructure_54CB504C0867004E07C5D028C0BF1C59 result = new AnonymousStructure_54CB504C0867004E07C5D028C0BF1C59();
        result = Buildins.function().createListPage(loadSelf_directedPracticeRecordTableView_jC_2CustomizeServiceMapper.getAnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED(filter, page, size, getTableField("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED", sort), order), loadSelf_directedPracticeRecordTableView_jC_2CustomizeServiceMapper.countAnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED(filter, page, size, getTableField("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED", sort), order).intValue(), AnonymousStructure_54CB504C0867004E07C5D028C0BF1C59.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadSelf_directedPracticeRecordTableView_jC_2CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("self_directedPracticeRecord.id", "`self_directedpracticerecord`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("self_directedPracticeRecord.createdTime", "`self_directedpracticerecord`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("self_directedPracticeRecord.updatedTime", "`self_directedpracticerecord`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("self_directedPracticeRecord.createdBy", "`self_directedpracticerecord`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("self_directedPracticeRecord.updatedBy", "`self_directedpracticerecord`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("self_directedPracticeRecord.userId", "`self_directedpracticerecord`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("self_directedPracticeRecord.recordAttachmentUrl", "`self_directedpracticerecord`.`record_attachment_url`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("self_directedPracticeRecord.txt", "`self_directedpracticerecord`.`txt`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("self_directedPracticeRecord.catalogId", "`self_directedpracticerecord`.`catalog_id`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("id", "`self_directedpracticerecord`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("createdTime", "`self_directedpracticerecord`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("updatedTime", "`self_directedpracticerecord`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("createdBy", "`self_directedpracticerecord`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("updatedBy", "`self_directedpracticerecord`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("userId", "`self_directedpracticerecord`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("recordAttachmentUrl", "`self_directedpracticerecord`.`record_attachment_url`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("txt", "`self_directedpracticerecord`.`txt`");
        orderByParamToColumnMap.get("AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED").put("catalogId", "`self_directedpracticerecord`.`catalog_id`");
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
