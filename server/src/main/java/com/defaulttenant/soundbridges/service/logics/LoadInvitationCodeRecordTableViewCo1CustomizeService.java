package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.InvitationCodeRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0F5DF2C760DC8A55F7FD81DF00112275; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadInvitationCodeRecordTableViewCo1CustomizeServiceMapper; 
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
public class LoadInvitationCodeRecordTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadInvitationCodeRecordTableViewCo1CustomizeServiceMapper loadInvitationCodeRecordTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_0F5DF2C760DC8A55F7FD81DF00112275 loadInvitationCodeRecordTableViewCo1(Long page, Long size, String sort, String order, InvitationCodeRecordEntity filter) {
        AnonymousStructure_0F5DF2C760DC8A55F7FD81DF00112275 result = new AnonymousStructure_0F5DF2C760DC8A55F7FD81DF00112275();
        result = Buildins.function().createListPage(loadInvitationCodeRecordTableViewCo1CustomizeServiceMapper.getAnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B(filter, page, size, getTableField("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B", sort), order), loadInvitationCodeRecordTableViewCo1CustomizeServiceMapper.countAnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B(filter, page, size, getTableField("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B", sort), order).intValue(), AnonymousStructure_0F5DF2C760DC8A55F7FD81DF00112275.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadInvitationCodeRecordTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("invitationCodeRecord.id", "`invitation_code_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("invitationCodeRecord.createdTime", "`invitation_code_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("invitationCodeRecord.updatedTime", "`invitation_code_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("invitationCodeRecord.createdBy", "`invitation_code_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("invitationCodeRecord.updatedBy", "`invitation_code_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("invitationCodeRecord.userId", "`invitation_code_record`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("invitationCodeRecord.code", "`invitation_code_record`.`code`");
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("invitationCodeRecord.isEffective", "`invitation_code_record`.`is_effective`");
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("id", "`invitation_code_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("createdTime", "`invitation_code_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("updatedTime", "`invitation_code_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("createdBy", "`invitation_code_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("updatedBy", "`invitation_code_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("userId", "`invitation_code_record`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("code", "`invitation_code_record`.`code`");
        orderByParamToColumnMap.get("AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B").put("isEffective", "`invitation_code_record`.`is_effective`");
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
