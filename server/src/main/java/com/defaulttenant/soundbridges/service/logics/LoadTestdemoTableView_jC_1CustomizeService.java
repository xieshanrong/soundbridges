package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_591C2A0244852F5FECC33BC205C1A8D6; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadTestdemoTableView_jC_1CustomizeServiceMapper; 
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
public class LoadTestdemoTableView_jC_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadTestdemoTableView_jC_1CustomizeServiceMapper loadTestdemoTableView_jC_1CustomizeServiceMapper;

    public AnonymousStructure_591C2A0244852F5FECC33BC205C1A8D6 loadTestdemoTableView_jC_1(Long page, Long size, String sort, String order, FileUploadRecordEntity filter) {
        AnonymousStructure_591C2A0244852F5FECC33BC205C1A8D6 result = new AnonymousStructure_591C2A0244852F5FECC33BC205C1A8D6();
        result = Buildins.function().createListPage(loadTestdemoTableView_jC_1CustomizeServiceMapper.getAnonymousStructure_7CC303023B16FC6482D95AF40ABD7523(filter, page, size, getTableField("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523", sort), order), loadTestdemoTableView_jC_1CustomizeServiceMapper.countAnonymousStructure_7CC303023B16FC6482D95AF40ABD7523(filter, page, size, getTableField("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523", sort), order).intValue(), AnonymousStructure_591C2A0244852F5FECC33BC205C1A8D6.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadTestdemoTableView_jC_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileUploadRecord.id", "`file_upload_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileUploadRecord.createdTime", "`file_upload_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileUploadRecord.updatedTime", "`file_upload_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileUploadRecord.createdBy", "`file_upload_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileUploadRecord.updatedBy", "`file_upload_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileUploadRecord.userid", "`file_upload_record`.`userid`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileUploadRecord.fileUrl", "`file_upload_record`.`file_url`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileUploadRecord.fileContent", "`file_upload_record`.`file_content`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileUploadRecord.contentId", "`file_upload_record`.`content_id`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileUploadRecord.fraction", "`file_upload_record`.`fraction`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileUploadRecord.fileSize", "`file_upload_record`.`file_size`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileUploadRecord.fileDuration", "`file_upload_record`.`file_duration`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("id", "`file_upload_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("createdTime", "`file_upload_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("updatedTime", "`file_upload_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("createdBy", "`file_upload_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("updatedBy", "`file_upload_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("userid", "`file_upload_record`.`userid`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileUrl", "`file_upload_record`.`file_url`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileContent", "`file_upload_record`.`file_content`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("contentId", "`file_upload_record`.`content_id`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fraction", "`file_upload_record`.`fraction`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileSize", "`file_upload_record`.`file_size`");
        orderByParamToColumnMap.get("AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523").put("fileDuration", "`file_upload_record`.`file_duration`");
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
