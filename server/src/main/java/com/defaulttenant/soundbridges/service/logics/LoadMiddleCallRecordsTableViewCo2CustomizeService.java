package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MiddleCallRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DBC45D3B0666F6D05DEFF15574102407; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LoadMiddleCallRecordsTableViewCo2CustomizeServiceMapper; 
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
public class LoadMiddleCallRecordsTableViewCo2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoadMiddleCallRecordsTableViewCo2CustomizeServiceMapper loadMiddleCallRecordsTableViewCo2CustomizeServiceMapper;

    public AnonymousStructure_DBC45D3B0666F6D05DEFF15574102407 loadMiddleCallRecordsTableViewCo2(Long page, Long size, String sort, String order, MiddleCallRecordsEntity filter) {
        AnonymousStructure_DBC45D3B0666F6D05DEFF15574102407 result = new AnonymousStructure_DBC45D3B0666F6D05DEFF15574102407();
        if (Buildins.function().hasValue(filter.numX)) {
            filter.numX = aesEncService.aesEnc(filter.numX); 
        } else {
        } 

        if (Buildins.function().hasValue(filter.numA)) {
            filter.numA = aesEncService.aesEnc(filter.numA); 
        } else {
        } 

        if (Buildins.function().hasValue(filter.numB)) {
            filter.numB = aesEncService.aesEnc(filter.numB); 
        } else {
        } 

        result = Buildins.function().createListPage(loadMiddleCallRecordsTableViewCo2CustomizeServiceMapper.getAnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546(filter, page, size, getTableField("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546", sort), order), loadMiddleCallRecordsTableViewCo2CustomizeServiceMapper.countAnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546(filter, page, size, getTableField("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546", sort), order).intValue(), AnonymousStructure_DBC45D3B0666F6D05DEFF15574102407.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadMiddleCallRecordsTableViewCo2CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("middleCallRecords.id", "`middle_call_records`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("middleCallRecords.createdTime", "`middle_call_records`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("middleCallRecords.updatedTime", "`middle_call_records`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("middleCallRecords.createdBy", "`middle_call_records`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("middleCallRecords.updatedBy", "`middle_call_records`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("middleCallRecords.numA", "`middle_call_records`.`num_a`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("middleCallRecords.numB", "`middle_call_records`.`num_b`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("middleCallRecords.numX", "`middle_call_records`.`num_x`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("middleCallRecords.remarks", "`middle_call_records`.`remarks`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("middleCallRecords.modelId", "`middle_call_records`.`model_id`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("middleCallRecords.callId", "`middle_call_records`.`call_id`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("middleCallRecords.ringingTime", "`middle_call_records`.`ringing_time`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("middleCallRecords.pickUpTime", "`middle_call_records`.`pick_up_time`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("middleCallRecords.hangUpTime", "`middle_call_records`.`hang_up_time`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("middleCallRecords.callEvent", "`middle_call_records`.`call_event`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("id", "`middle_call_records`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("createdTime", "`middle_call_records`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("updatedTime", "`middle_call_records`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("createdBy", "`middle_call_records`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("updatedBy", "`middle_call_records`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("numA", "`middle_call_records`.`num_a`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("numB", "`middle_call_records`.`num_b`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("numX", "`middle_call_records`.`num_x`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("remarks", "`middle_call_records`.`remarks`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("modelId", "`middle_call_records`.`model_id`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("callId", "`middle_call_records`.`call_id`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("ringingTime", "`middle_call_records`.`ringing_time`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("pickUpTime", "`middle_call_records`.`pick_up_time`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("hangUpTime", "`middle_call_records`.`hang_up_time`");
        orderByParamToColumnMap.get("AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546").put("callEvent", "`middle_call_records`.`call_event`");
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
