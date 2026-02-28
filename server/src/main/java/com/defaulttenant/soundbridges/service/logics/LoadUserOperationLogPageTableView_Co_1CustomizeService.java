package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesActionRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D3E69A5D81C195D5F8D3D3C37C903F83; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LoadUserOperationLogPageTableView_Co_1CustomizeServiceMapper; 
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
public class LoadUserOperationLogPageTableView_Co_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoadUserOperationLogPageTableView_Co_1CustomizeServiceMapper loadUserOperationLogPageTableView_Co_1CustomizeServiceMapper;

    public AnonymousStructure_D3E69A5D81C195D5F8D3D3C37C903F83 loadUserOperationLogPageTableView_Co_1(Long page, Long size, String sort, String order, SoundBridgesActionRecordsEntity filter, String phoneStr, ZonedDateTime statime, ZonedDateTime endtime) {
        AnonymousStructure_D3E69A5D81C195D5F8D3D3C37C903F83 result = new AnonymousStructure_D3E69A5D81C195D5F8D3D3C37C903F83();
        if (Buildins.function().hasValue(phoneStr)) {
            phoneStr = aesEncService.aesEnc(phoneStr); 
            result = Buildins.function().createListPage(loadUserOperationLogPageTableView_Co_1CustomizeServiceMapper.getAnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9(filter, phoneStr, statime, page, size, endtime, getTableField("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9", sort), order), loadUserOperationLogPageTableView_Co_1CustomizeServiceMapper.countAnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9(filter, phoneStr, statime, page, size, endtime, getTableField("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9", sort), order).intValue(), AnonymousStructure_D3E69A5D81C195D5F8D3D3C37C903F83.class); 
        } else {
            result = Buildins.function().createListPage(loadUserOperationLogPageTableView_Co_1CustomizeServiceMapper.getAnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F91(filter, statime, page, size, endtime, getTableField("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9", sort), order), loadUserOperationLogPageTableView_Co_1CustomizeServiceMapper.countAnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F91(filter, statime, page, size, endtime, getTableField("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9", sort), order).intValue(), AnonymousStructure_D3E69A5D81C195D5F8D3D3C37C903F83.class); 
        } 

        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadUserOperationLogPageTableView_Co_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("soundBridgesActionRecords.id", "`sound_bridges_action_records`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("soundBridgesActionRecords.createdTime", "`sound_bridges_action_records`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("soundBridgesActionRecords.updatedTime", "`sound_bridges_action_records`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("soundBridgesActionRecords.createdBy", "`sound_bridges_action_records`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("soundBridgesActionRecords.updatedBy", "`sound_bridges_action_records`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("soundBridgesActionRecords.userId", "`sound_bridges_action_records`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("soundBridgesActionRecords.type", "`sound_bridges_action_records`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("soundBridgesActionRecords.logContent", "`sound_bridges_action_records`.`log_content`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.id", "`lcap_user_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.createdTime", "`lcap_user_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.updatedTime", "`lcap_user_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.userId", "`lcap_user_49dec6`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.userName", "`lcap_user_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.password", "`lcap_user_49dec6`.`password`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.phone", "`lcap_user_49dec6`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.email", "`lcap_user_49dec6`.`email`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.displayName", "`lcap_user_49dec6`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.status", "`lcap_user_49dec6`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.source", "`lcap_user_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.directLeaderId", "`lcap_user_49dec6`.`direct_leader_id`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.densePhone", "`lcap_user_49dec6`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.openid", "`lcap_user_49dec6`.`openid`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.proPictureUrl", "`lcap_user_49dec6`.`pro_picture_url`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("lCAPUser.insideUser", "`lcap_user_49dec6`.`inside_user`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("id", "`sound_bridges_action_records`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("createdTime", "`sound_bridges_action_records`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("updatedTime", "`sound_bridges_action_records`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("createdBy", "`sound_bridges_action_records`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("updatedBy", "`sound_bridges_action_records`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("userId", "`sound_bridges_action_records`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("type", "`sound_bridges_action_records`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("logContent", "`sound_bridges_action_records`.`log_content`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("userName", "`lcap_user_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("password", "`lcap_user_49dec6`.`password`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("phone", "`lcap_user_49dec6`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("email", "`lcap_user_49dec6`.`email`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("displayName", "`lcap_user_49dec6`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("status", "`lcap_user_49dec6`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("source", "`lcap_user_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("directLeaderId", "`lcap_user_49dec6`.`direct_leader_id`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("densePhone", "`lcap_user_49dec6`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("openid", "`lcap_user_49dec6`.`openid`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("proPictureUrl", "`lcap_user_49dec6`.`pro_picture_url`");
        orderByParamToColumnMap.get("AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9").put("insideUser", "`lcap_user_49dec6`.`inside_user`");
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
