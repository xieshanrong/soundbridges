package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentWhitelistEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B2FF57C319BBA76F3B31802EF848974C; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LoadUserEnrollmentWhitelistTableViewCo1CustomizeServiceMapper; 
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
public class LoadUserEnrollmentWhitelistTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoadUserEnrollmentWhitelistTableViewCo1CustomizeServiceMapper loadUserEnrollmentWhitelistTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_B2FF57C319BBA76F3B31802EF848974C loadUserEnrollmentWhitelistTableViewCo1(Long page, Long size, String sort, String order, UserEnrollmentWhitelistEntity filter) {
        AnonymousStructure_B2FF57C319BBA76F3B31802EF848974C result = new AnonymousStructure_B2FF57C319BBA76F3B31802EF848974C();
        filter.phone = aesEncService.aesEnc(filter.phone); 
        result = Buildins.function().createListPage(loadUserEnrollmentWhitelistTableViewCo1CustomizeServiceMapper.getAnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956(filter, page, size, getTableField("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956", sort), order), loadUserEnrollmentWhitelistTableViewCo1CustomizeServiceMapper.countAnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956(filter, page, size, getTableField("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956", sort), order).intValue(), AnonymousStructure_B2FF57C319BBA76F3B31802EF848974C.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadUserEnrollmentWhitelistTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("userEnrollmentWhitelist.id", "`user_enrollment_whitelist`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("userEnrollmentWhitelist.createdTime", "`user_enrollment_whitelist`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("userEnrollmentWhitelist.updatedTime", "`user_enrollment_whitelist`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("userEnrollmentWhitelist.createdBy", "`user_enrollment_whitelist`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("userEnrollmentWhitelist.updatedBy", "`user_enrollment_whitelist`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("userEnrollmentWhitelist.phone", "`user_enrollment_whitelist`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("userEnrollmentWhitelist.densePhone", "`user_enrollment_whitelist`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("userEnrollmentWhitelist.denseUserName", "`user_enrollment_whitelist`.`dense_user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("userEnrollmentWhitelist.userName", "`user_enrollment_whitelist`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("id", "`user_enrollment_whitelist`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("createdTime", "`user_enrollment_whitelist`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("updatedTime", "`user_enrollment_whitelist`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("createdBy", "`user_enrollment_whitelist`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("updatedBy", "`user_enrollment_whitelist`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("phone", "`user_enrollment_whitelist`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("densePhone", "`user_enrollment_whitelist`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("denseUserName", "`user_enrollment_whitelist`.`dense_user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956").put("userName", "`user_enrollment_whitelist`.`user_name`");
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
