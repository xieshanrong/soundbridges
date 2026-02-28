package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B4C1AFE0D2BADA412923BB3CD9732197; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LoadCloudDiskManagementTableView_jC_1CustomizeServiceMapper; 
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
public class LoadCloudDiskManagementTableView_jC_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoadCloudDiskManagementTableView_jC_1CustomizeServiceMapper loadCloudDiskManagementTableView_jC_1CustomizeServiceMapper;

    public AnonymousStructure_B4C1AFE0D2BADA412923BB3CD9732197 loadCloudDiskManagementTableView_jC_1(Long page, Long size, String sort, String order, CloudDiskRecordEntity filter, String ph) {
        AnonymousStructure_B4C1AFE0D2BADA412923BB3CD9732197 result = new AnonymousStructure_B4C1AFE0D2BADA412923BB3CD9732197();
        ph = aesEncService.aesEnc(ph); 
        result = Buildins.function().createListPage(loadCloudDiskManagementTableView_jC_1CustomizeServiceMapper.getAnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306(filter, page, size, ph, getTableField("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306", sort), order), loadCloudDiskManagementTableView_jC_1CustomizeServiceMapper.countAnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306(filter, page, size, ph, getTableField("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306", sort), order).intValue(), AnonymousStructure_B4C1AFE0D2BADA412923BB3CD9732197.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadCloudDiskManagementTableView_jC_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("cloudDiskRecord.id", "`cloud_disk_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("cloudDiskRecord.createdTime", "`cloud_disk_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("cloudDiskRecord.updatedTime", "`cloud_disk_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("cloudDiskRecord.createdBy", "`cloud_disk_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("cloudDiskRecord.updatedBy", "`cloud_disk_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("cloudDiskRecord.userId", "`cloud_disk_record`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("cloudDiskRecord.token", "`cloud_disk_record`.`token`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("cloudDiskRecord.startTime", "`cloud_disk_record`.`start_time`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("cloudDiskRecord.expireTime", "`cloud_disk_record`.`expire_time`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("cloudDiskRecord.uuid", "`cloud_disk_record`.`uuid`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.id", "`lcap_user_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.createdTime", "`lcap_user_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.updatedTime", "`lcap_user_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.userId", "`lcap_user_49dec6`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.userName", "`lcap_user_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.password", "`lcap_user_49dec6`.`password`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.phone", "`lcap_user_49dec6`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.email", "`lcap_user_49dec6`.`email`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.displayName", "`lcap_user_49dec6`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.status", "`lcap_user_49dec6`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.source", "`lcap_user_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.directLeaderId", "`lcap_user_49dec6`.`direct_leader_id`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.densePhone", "`lcap_user_49dec6`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.openid", "`lcap_user_49dec6`.`openid`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.proPictureUrl", "`lcap_user_49dec6`.`pro_picture_url`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("lCAPUser.insideUser", "`lcap_user_49dec6`.`inside_user`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("id", "`cloud_disk_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("createdTime", "`cloud_disk_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("updatedTime", "`cloud_disk_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("createdBy", "`cloud_disk_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("updatedBy", "`cloud_disk_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("userId", "`cloud_disk_record`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("token", "`cloud_disk_record`.`token`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("startTime", "`cloud_disk_record`.`start_time`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("expireTime", "`cloud_disk_record`.`expire_time`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("uuid", "`cloud_disk_record`.`uuid`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("userName", "`lcap_user_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("password", "`lcap_user_49dec6`.`password`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("phone", "`lcap_user_49dec6`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("email", "`lcap_user_49dec6`.`email`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("displayName", "`lcap_user_49dec6`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("status", "`lcap_user_49dec6`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("source", "`lcap_user_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("directLeaderId", "`lcap_user_49dec6`.`direct_leader_id`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("densePhone", "`lcap_user_49dec6`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("openid", "`lcap_user_49dec6`.`openid`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("proPictureUrl", "`lcap_user_49dec6`.`pro_picture_url`");
        orderByParamToColumnMap.get("AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306").put("insideUser", "`lcap_user_49dec6`.`inside_user`");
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
