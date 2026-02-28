package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DBC8349DF3F2590BACA1660D03CBC633; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LoadUserEnrollmentPageTableViewCo2CustomizeServiceMapper; 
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
public class LoadUserEnrollmentPageTableViewCo2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoadUserEnrollmentPageTableViewCo2CustomizeServiceMapper loadUserEnrollmentPageTableViewCo2CustomizeServiceMapper;

    public AnonymousStructure_DBC8349DF3F2590BACA1660D03CBC633 loadUserEnrollmentPageTableViewCo2(Long page, Long size, String sort, String order, UserEnrollmentEntity filter, ZonedDateTime endTime, ZonedDateTime startTime) {
        AnonymousStructure_DBC8349DF3F2590BACA1660D03CBC633 result = new AnonymousStructure_DBC8349DF3F2590BACA1660D03CBC633();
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

        result = Buildins.function().createListPage(loadUserEnrollmentPageTableViewCo2CustomizeServiceMapper.getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(filter, page, size, startTime, endTime, getTableField("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230", sort), order), loadUserEnrollmentPageTableViewCo2CustomizeServiceMapper.countAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(filter, page, size, startTime, endTime, getTableField("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230", sort), order).intValue(), AnonymousStructure_DBC8349DF3F2590BACA1660D03CBC633.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadUserEnrollmentPageTableViewCo2CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.id", "`user_enrollment`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.createdTime", "`user_enrollment`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.updatedTime", "`user_enrollment`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.createdBy", "`user_enrollment`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.updatedBy", "`user_enrollment`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.userId", "`user_enrollment`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.activityId", "`user_enrollment`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.userName", "`user_enrollment`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.userPhone", "`user_enrollment`.`user_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.userIdNumber", "`user_enrollment`.`user_id_number`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.imgUrl", "`user_enrollment`.`img_url`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.registrationStatus", "`user_enrollment`.`registration_status`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.submissionTime", "`user_enrollment`.`submission_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.reason", "`user_enrollment`.`reason`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.isRead", "`user_enrollment`.`is_read`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.expTime", "`user_enrollment`.`exp_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.verify", "`user_enrollment`.`verify`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.densePhone", "`user_enrollment`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.denseUserIdNumber", "`user_enrollment`.`dense_user_id_number`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.denseUserName", "`user_enrollment`.`dense_user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.isDelete", "`user_enrollment`.`is_delete`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userEnrollment.isWhitelist", "`user_enrollment`.`is_whitelist`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("id", "`user_enrollment`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("createdTime", "`user_enrollment`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("updatedTime", "`user_enrollment`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("createdBy", "`user_enrollment`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("updatedBy", "`user_enrollment`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userId", "`user_enrollment`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("activityId", "`user_enrollment`.`activity_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userName", "`user_enrollment`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userPhone", "`user_enrollment`.`user_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("userIdNumber", "`user_enrollment`.`user_id_number`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("imgUrl", "`user_enrollment`.`img_url`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("registrationStatus", "`user_enrollment`.`registration_status`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("submissionTime", "`user_enrollment`.`submission_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("reason", "`user_enrollment`.`reason`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("isRead", "`user_enrollment`.`is_read`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("expTime", "`user_enrollment`.`exp_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("verify", "`user_enrollment`.`verify`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("densePhone", "`user_enrollment`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("denseUserIdNumber", "`user_enrollment`.`dense_user_id_number`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("denseUserName", "`user_enrollment`.`dense_user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("isDelete", "`user_enrollment`.`is_delete`");
        orderByParamToColumnMap.get("AnonymousStructure_6CACD5355A1D182591C8B4B78879C230").put("isWhitelist", "`user_enrollment`.`is_whitelist`");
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
