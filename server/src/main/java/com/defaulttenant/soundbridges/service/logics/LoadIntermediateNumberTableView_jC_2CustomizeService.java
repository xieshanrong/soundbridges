package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CallRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F300C0069035C5C8CE3D2A30E4F906CA; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LoadIntermediateNumberTableView_jC_2CustomizeServiceMapper; 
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
public class LoadIntermediateNumberTableView_jC_2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoadIntermediateNumberTableView_jC_2CustomizeServiceMapper loadIntermediateNumberTableView_jC_2CustomizeServiceMapper;

    public AnonymousStructure_F300C0069035C5C8CE3D2A30E4F906CA loadIntermediateNumberTableView_jC_2(Long page, Long size, String sort, String order, CallRecordsEntity filter) {
        AnonymousStructure_F300C0069035C5C8CE3D2A30E4F906CA result = new AnonymousStructure_F300C0069035C5C8CE3D2A30E4F906CA();
        if (Buildins.function().hasValue(filter.numX)) {
            filter.numX = aesEncService.aesEnc(filter.numX); 
        } else {
        } 

        if (Buildins.function().hasValue(filter.numA)) {
            filter.numA = aesEncService.aesEnc(filter.numA); 
        } else {
        } 

        filter.numB = aesEncService.aesEnc(filter.numB); 
        result = Buildins.function().createListPage(loadIntermediateNumberTableView_jC_2CustomizeServiceMapper.getAnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735(filter, page, size, getTableField("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735", sort), order), loadIntermediateNumberTableView_jC_2CustomizeServiceMapper.countAnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735(filter, page, size, getTableField("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735", sort), order).intValue(), AnonymousStructure_F300C0069035C5C8CE3D2A30E4F906CA.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadIntermediateNumberTableView_jC_2CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("callRecords.id", "`call_records`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("callRecords.createdTime", "`call_records`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("callRecords.updatedTime", "`call_records`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("callRecords.createdBy", "`call_records`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("callRecords.updatedBy", "`call_records`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("callRecords.numA", "`call_records`.`num_a`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("callRecords.numB", "`call_records`.`num_b`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("callRecords.listener", "`call_records`.`listener`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("callRecords.callId", "`call_records`.`call_id`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("callRecords.isAdd", "`call_records`.`is_add`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("callRecords.numX", "`call_records`.`num_x`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("callRecords.modelId", "`call_records`.`model_id`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("id", "`call_records`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("createdTime", "`call_records`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("updatedTime", "`call_records`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("createdBy", "`call_records`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("updatedBy", "`call_records`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("numA", "`call_records`.`num_a`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("numB", "`call_records`.`num_b`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("listener", "`call_records`.`listener`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("callId", "`call_records`.`call_id`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("isAdd", "`call_records`.`is_add`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("numX", "`call_records`.`num_x`");
        orderByParamToColumnMap.get("AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735").put("modelId", "`call_records`.`model_id`");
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
