package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7FC70F6D68CDC77B443117AA33B860FD; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadProgressAndSendSmsTableViewCo3CustomizeServiceMapper; 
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
public class LoadProgressAndSendSmsTableViewCo3CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadProgressAndSendSmsTableViewCo3CustomizeServiceMapper loadProgressAndSendSmsTableViewCo3CustomizeServiceMapper;

    public AnonymousStructure_7FC70F6D68CDC77B443117AA33B860FD loadProgressAndSendSmsTableViewCo3(Long page, Long size, String sort, String order) {
        AnonymousStructure_7FC70F6D68CDC77B443117AA33B860FD result = new AnonymousStructure_7FC70F6D68CDC77B443117AA33B860FD();
        result = Buildins.function().createListPage(loadProgressAndSendSmsTableViewCo3CustomizeServiceMapper.getAnonymousStructure_087C3D0F153420E25215125303ED26FB(page, size, getTableField("AnonymousStructure_087C3D0F153420E25215125303ED26FB", sort), order), loadProgressAndSendSmsTableViewCo3CustomizeServiceMapper.countAnonymousStructure_087C3D0F153420E25215125303ED26FB(page, size, getTableField("AnonymousStructure_087C3D0F153420E25215125303ED26FB", sort), order).intValue(), AnonymousStructure_7FC70F6D68CDC77B443117AA33B860FD.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadProgressAndSendSmsTableViewCo3CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_087C3D0F153420E25215125303ED26FB", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("smsTemplate.id", "`sms_template`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("smsTemplate.createdTime", "`sms_template`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("smsTemplate.updatedTime", "`sms_template`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("smsTemplate.createdBy", "`sms_template`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("smsTemplate.updatedBy", "`sms_template`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("smsTemplate.type", "`sms_template`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("smsTemplate.templateId", "`sms_template`.`template_id`");
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("smsTemplate.templateContent", "`sms_template`.`template_content`");
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("id", "`sms_template`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("createdTime", "`sms_template`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("updatedTime", "`sms_template`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("createdBy", "`sms_template`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("updatedBy", "`sms_template`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("type", "`sms_template`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("templateId", "`sms_template`.`template_id`");
        orderByParamToColumnMap.get("AnonymousStructure_087C3D0F153420E25215125303ED26FB").put("templateContent", "`sms_template`.`template_content`");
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
