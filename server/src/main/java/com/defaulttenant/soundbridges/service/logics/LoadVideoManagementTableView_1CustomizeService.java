package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.VideoParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2F707D3FBE234440A3D2E2631E1E6655; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LoadVideoManagementTableView_1CustomizeServiceMapper; 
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
public class LoadVideoManagementTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoadVideoManagementTableView_1CustomizeServiceMapper loadVideoManagementTableView_1CustomizeServiceMapper;

    public AnonymousStructure_2F707D3FBE234440A3D2E2631E1E6655 loadVideoManagementTableView_1(Long page, Long size, String sort, String order, VideoParamStructure filter) {
        String phone = "";
        AnonymousStructure_2F707D3FBE234440A3D2E2631E1E6655 result = new AnonymousStructure_2F707D3FBE234440A3D2E2631E1E6655();
        if (Buildins.function().hasValue(filter.phone)) {
            phone = aesEncService.aesEnc(filter.phone); 
            filter.phone = phone; 
        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("入参：")).append(Buildins.function().toString(filter)).toString()));
        result = Buildins.function().createListPage(loadVideoManagementTableView_1CustomizeServiceMapper.getAnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508(filter, page, size, getTableField("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508", sort), order), loadVideoManagementTableView_1CustomizeServiceMapper.countAnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508(filter, page, size, getTableField("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508", sort), order).intValue(), AnonymousStructure_2F707D3FBE234440A3D2E2631E1E6655.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadVideoManagementTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileUploadRecord.id", "`file_upload_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileUploadRecord.createdTime", "`file_upload_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileUploadRecord.updatedTime", "`file_upload_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileUploadRecord.createdBy", "`file_upload_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileUploadRecord.updatedBy", "`file_upload_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileUploadRecord.userid", "`file_upload_record`.`userid`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileUploadRecord.fileUrl", "`file_upload_record`.`file_url`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileUploadRecord.fileContent", "`file_upload_record`.`file_content`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileUploadRecord.contentId", "`file_upload_record`.`content_id`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileUploadRecord.fraction", "`file_upload_record`.`fraction`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileUploadRecord.fileSize", "`file_upload_record`.`file_size`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileUploadRecord.fileDuration", "`file_upload_record`.`file_duration`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.id", "`lcap_user_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.createdTime", "`lcap_user_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.updatedTime", "`lcap_user_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.userId", "`lcap_user_49dec6`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.userName", "`lcap_user_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.password", "`lcap_user_49dec6`.`password`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.phone", "`lcap_user_49dec6`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.email", "`lcap_user_49dec6`.`email`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.displayName", "`lcap_user_49dec6`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.status", "`lcap_user_49dec6`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.source", "`lcap_user_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.directLeaderId", "`lcap_user_49dec6`.`direct_leader_id`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.densePhone", "`lcap_user_49dec6`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.openid", "`lcap_user_49dec6`.`openid`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.proPictureUrl", "`lcap_user_49dec6`.`pro_picture_url`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("lCAPUser.insideUser", "`lcap_user_49dec6`.`inside_user`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("id", "`file_upload_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("createdTime", "`file_upload_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("updatedTime", "`file_upload_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("createdBy", "`file_upload_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("updatedBy", "`file_upload_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("userid", "`file_upload_record`.`userid`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileUrl", "`file_upload_record`.`file_url`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileContent", "`file_upload_record`.`file_content`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("contentId", "`file_upload_record`.`content_id`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fraction", "`file_upload_record`.`fraction`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileSize", "`file_upload_record`.`file_size`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("fileDuration", "`file_upload_record`.`file_duration`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("userId", "`lcap_user_49dec6`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("userName", "`lcap_user_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("password", "`lcap_user_49dec6`.`password`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("phone", "`lcap_user_49dec6`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("email", "`lcap_user_49dec6`.`email`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("displayName", "`lcap_user_49dec6`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("status", "`lcap_user_49dec6`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("source", "`lcap_user_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("directLeaderId", "`lcap_user_49dec6`.`direct_leader_id`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("densePhone", "`lcap_user_49dec6`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("openid", "`lcap_user_49dec6`.`openid`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("proPictureUrl", "`lcap_user_49dec6`.`pro_picture_url`");
        orderByParamToColumnMap.get("AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508").put("insideUser", "`lcap_user_49dec6`.`inside_user`");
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
