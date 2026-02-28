package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserCancelRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_05385CB5349C64FAB44568FACDE281FE; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LoadUserCancelRecordTableViewCo1CustomizeServiceMapper; 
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
public class LoadUserCancelRecordTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoadUserCancelRecordTableViewCo1CustomizeServiceMapper loadUserCancelRecordTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_05385CB5349C64FAB44568FACDE281FE loadUserCancelRecordTableViewCo1(Long page, Long size, String sort, String order, UserCancelRecordEntity filter) {
        AnonymousStructure_05385CB5349C64FAB44568FACDE281FE result = new AnonymousStructure_05385CB5349C64FAB44568FACDE281FE();
        if (Buildins.function().hasValue(filter.phone)) {
            filter.phone = aesEncService.aesEnc(filter.phone); 
        } else {
        } 

        result = Buildins.function().createListPage(loadUserCancelRecordTableViewCo1CustomizeServiceMapper.getAnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788(filter, page, size, getTableField("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788", sort), order), loadUserCancelRecordTableViewCo1CustomizeServiceMapper.countAnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788(filter, page, size, getTableField("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788", sort), order).intValue(), AnonymousStructure_05385CB5349C64FAB44568FACDE281FE.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadUserCancelRecordTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userCancelRecord.id", "`user_cancel_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userCancelRecord.createdTime", "`user_cancel_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userCancelRecord.updatedTime", "`user_cancel_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userCancelRecord.createdBy", "`user_cancel_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userCancelRecord.updatedBy", "`user_cancel_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userCancelRecord.userId", "`user_cancel_record`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userCancelRecord.userName", "`user_cancel_record`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userCancelRecord.phone", "`user_cancel_record`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userCancelRecord.registerTime", "`user_cancel_record`.`register_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userCancelRecord.cancelTime", "`user_cancel_record`.`cancel_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userCancelRecord.cancelSource", "`user_cancel_record`.`cancel_source`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userCancelRecord.cancelReason", "`user_cancel_record`.`cancel_reason`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userCancelRecord.isReRegister", "`user_cancel_record`.`is_re_register`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userCancelRecord.reRregisterUserId", "`user_cancel_record`.`re_rregister_user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("id", "`user_cancel_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("createdTime", "`user_cancel_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("updatedTime", "`user_cancel_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("createdBy", "`user_cancel_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("updatedBy", "`user_cancel_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userId", "`user_cancel_record`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("userName", "`user_cancel_record`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("phone", "`user_cancel_record`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("registerTime", "`user_cancel_record`.`register_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("cancelTime", "`user_cancel_record`.`cancel_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("cancelSource", "`user_cancel_record`.`cancel_source`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("cancelReason", "`user_cancel_record`.`cancel_reason`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("isReRegister", "`user_cancel_record`.`is_re_register`");
        orderByParamToColumnMap.get("AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788").put("reRregisterUserId", "`user_cancel_record`.`re_rregister_user_id`");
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
