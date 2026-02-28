package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentFailureListEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_89E8D52C7646896F05712D22568C9E1A; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LoadUserEnrollmentFaifurePageTableViewCo1CustomizeServiceMapper; 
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
public class LoadUserEnrollmentFaifurePageTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoadUserEnrollmentFaifurePageTableViewCo1CustomizeServiceMapper loadUserEnrollmentFaifurePageTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_89E8D52C7646896F05712D22568C9E1A loadUserEnrollmentFaifurePageTableViewCo1(Long page, Long size, String sort, String order, UserEnrollmentFailureListEntity filter) {
        AnonymousStructure_89E8D52C7646896F05712D22568C9E1A result = new AnonymousStructure_89E8D52C7646896F05712D22568C9E1A();
        if (Buildins.function().hasValue(filter.userPhone)) {
            filter.userPhone = aesEncService.aesEnc(filter.userPhone); 
        } else {
        } 

        if (Buildins.function().hasValue(filter.userIdNumber)) {
            filter.userPhone = aesEncService.aesEnc(filter.userIdNumber); 
        } else {
        } 

        if (Buildins.function().hasValue(filter.userName)) {
            filter.userPhone = aesEncService.aesEnc(filter.userName); 
        } else {
        } 

        result = Buildins.function().createListPage(loadUserEnrollmentFaifurePageTableViewCo1CustomizeServiceMapper.getAnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3(filter, page, size, getTableField("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3", sort), order), loadUserEnrollmentFaifurePageTableViewCo1CustomizeServiceMapper.countAnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3(filter, page, size, getTableField("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3", sort), order).intValue(), AnonymousStructure_89E8D52C7646896F05712D22568C9E1A.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadUserEnrollmentFaifurePageTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("userEnrollmentFailureList.id", "`user_enrollment_failure_list`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("userEnrollmentFailureList.createdTime", "`user_enrollment_failure_list`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("userEnrollmentFailureList.updatedTime", "`user_enrollment_failure_list`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("userEnrollmentFailureList.createdBy", "`user_enrollment_failure_list`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("userEnrollmentFailureList.updatedBy", "`user_enrollment_failure_list`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("userEnrollmentFailureList.activityId", "`user_enrollment_failure_list`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("userEnrollmentFailureList.userName", "`user_enrollment_failure_list`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("userEnrollmentFailureList.userPhone", "`user_enrollment_failure_list`.`user_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("userEnrollmentFailureList.userIdNumber", "`user_enrollment_failure_list`.`user_id_number`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("userEnrollmentFailureList.denseUserIdNumber", "`user_enrollment_failure_list`.`dense_user_id_number`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("userEnrollmentFailureList.denseUserName", "`user_enrollment_failure_list`.`dense_user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("userEnrollmentFailureList.densePhone", "`user_enrollment_failure_list`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("id", "`user_enrollment_failure_list`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("createdTime", "`user_enrollment_failure_list`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("updatedTime", "`user_enrollment_failure_list`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("createdBy", "`user_enrollment_failure_list`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("updatedBy", "`user_enrollment_failure_list`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("activityId", "`user_enrollment_failure_list`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("userName", "`user_enrollment_failure_list`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("userPhone", "`user_enrollment_failure_list`.`user_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("userIdNumber", "`user_enrollment_failure_list`.`user_id_number`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("denseUserIdNumber", "`user_enrollment_failure_list`.`dense_user_id_number`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("denseUserName", "`user_enrollment_failure_list`.`dense_user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3").put("densePhone", "`user_enrollment_failure_list`.`dense_phone`");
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
