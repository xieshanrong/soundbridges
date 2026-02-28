package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SmsSendRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F99A3D43FD7BD52C4DEDDCF4DA66B6B5; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadSendSmsRecordTableViewCo1CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.lang.reflect.Field; 
import java.time.ZonedDateTime; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadSendSmsRecordTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadSendSmsRecordTableViewCo1CustomizeServiceMapper loadSendSmsRecordTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_F99A3D43FD7BD52C4DEDDCF4DA66B6B5 loadSendSmsRecordTableViewCo1(Long page, Long size, String sort, String order, SmsSendRecordEntity filter, ZonedDateTime startTime, ZonedDateTime endTime, String phone) {
        AnonymousStructure_F99A3D43FD7BD52C4DEDDCF4DA66B6B5 result = new AnonymousStructure_F99A3D43FD7BD52C4DEDDCF4DA66B6B5();
        result = Buildins.function().createListPage(loadSendSmsRecordTableViewCo1CustomizeServiceMapper.getAnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6(filter, phone, page, size, startTime, endTime, getTableField("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6", sort), order), loadSendSmsRecordTableViewCo1CustomizeServiceMapper.countAnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6(filter, phone, page, size, startTime, endTime, getTableField("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6", sort), order).intValue(), AnonymousStructure_F99A3D43FD7BD52C4DEDDCF4DA66B6B5.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadSendSmsRecordTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("smsSendRecord.id", "`sms_send_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("smsSendRecord.createdTime", "`sms_send_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("smsSendRecord.updatedTime", "`sms_send_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("smsSendRecord.createdBy", "`sms_send_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("smsSendRecord.updatedBy", "`sms_send_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("smsSendRecord.modelId", "`sms_send_record`.`model_id`");
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("smsSendRecord.userId", "`sms_send_record`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("smsSendRecord.phone", "`sms_send_record`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("id", "`sms_send_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("createdTime", "`sms_send_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("updatedTime", "`sms_send_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("createdBy", "`sms_send_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("updatedBy", "`sms_send_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("modelId", "`sms_send_record`.`model_id`");
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("userId", "`sms_send_record`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6").put("phone", "`sms_send_record`.`phone`");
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
