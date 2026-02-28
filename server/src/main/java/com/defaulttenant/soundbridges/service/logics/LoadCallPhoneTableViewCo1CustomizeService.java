package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CallPhoneEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8FACB83882A3FF2354996B4F1D026343; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadCallPhoneTableViewCo1CustomizeServiceMapper; 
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
public class LoadCallPhoneTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadCallPhoneTableViewCo1CustomizeServiceMapper loadCallPhoneTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_8FACB83882A3FF2354996B4F1D026343 loadCallPhoneTableViewCo1(Long page, Long size, String sort, String order, CallPhoneEntity filter) {
        AnonymousStructure_8FACB83882A3FF2354996B4F1D026343 result = new AnonymousStructure_8FACB83882A3FF2354996B4F1D026343();
        result = Buildins.function().createListPage(loadCallPhoneTableViewCo1CustomizeServiceMapper.getAnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D(filter, page, size, getTableField("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D", sort), order), loadCallPhoneTableViewCo1CustomizeServiceMapper.countAnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D(filter, page, size, getTableField("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D", sort), order).intValue(), AnonymousStructure_8FACB83882A3FF2354996B4F1D026343.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadCallPhoneTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D").put("callPhone.id", "`call_phone`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D").put("callPhone.createdTime", "`call_phone`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D").put("callPhone.updatedTime", "`call_phone`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D").put("callPhone.createdBy", "`call_phone`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D").put("callPhone.updatedBy", "`call_phone`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D").put("callPhone.type", "`call_phone`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D").put("callPhone.phone", "`call_phone`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D").put("id", "`call_phone`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D").put("createdTime", "`call_phone`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D").put("updatedTime", "`call_phone`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D").put("createdBy", "`call_phone`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D").put("updatedBy", "`call_phone`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D").put("type", "`call_phone`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D").put("phone", "`call_phone`.`phone`");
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
