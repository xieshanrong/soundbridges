package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.FaceParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AD350F2775EB1B70176965CAF777C6B1; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LoadSessionContentManageTableView_1CustomizeServiceMapper; 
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
public class LoadSessionContentManageTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoadSessionContentManageTableView_1CustomizeServiceMapper loadSessionContentManageTableView_1CustomizeServiceMapper;

    public AnonymousStructure_AD350F2775EB1B70176965CAF777C6B1 loadSessionContentManageTableView_1(Long page, Long size, String sort, String order, FaceParamStructure filter) {
        String phone = "";
        AnonymousStructure_AD350F2775EB1B70176965CAF777C6B1 result = new AnonymousStructure_AD350F2775EB1B70176965CAF777C6B1();
        if (Buildins.function().hasValue(filter.phone)) {
            phone = aesEncService.aesEnc(filter.phone); 
            filter.phone = phone; 
        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用loadSessionContentManageTableView_1入参：")).append(Buildins.function().toString(filter)).toString()));
        result = Buildins.function().createListPage(loadSessionContentManageTableView_1CustomizeServiceMapper.getAnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C(filter, page, size, getTableField("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C", sort), order), loadSessionContentManageTableView_1CustomizeServiceMapper.countAnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C(filter, page, size, getTableField("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C", sort), order).intValue(), AnonymousStructure_AD350F2775EB1B70176965CAF777C6B1.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadSessionContentManageTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.id", "`session_content`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.createdTime", "`session_content`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.updatedTime", "`session_content`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.createdBy", "`session_content`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.updatedBy", "`session_content`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.content", "`session_content`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.type", "`session_content`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.mediaUrl", "`session_content`.`media_url`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.isUser", "`session_content`.`is_user`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.duration", "`session_content`.`duration`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.editedText", "`session_content`.`edited_text`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.size", "`session_content`.`size`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.title", "`session_content`.`title`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.audioUUid", "`session_content`.`audio_u_uid`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.operationType", "`session_content`.`operation_type`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.sessionId", "`session_content`.`session_id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.userId", "`session_content`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionContent.modalId", "`session_content`.`modal_id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("singleSessionMapping.id", "`single_session_mapping`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("singleSessionMapping.createdTime", "`single_session_mapping`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("singleSessionMapping.updatedTime", "`single_session_mapping`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("singleSessionMapping.createdBy", "`single_session_mapping`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("singleSessionMapping.updatedBy", "`single_session_mapping`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("singleSessionMapping.userId", "`single_session_mapping`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("singleSessionMapping.contentId", "`single_session_mapping`.`content_id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("singleSessionMapping.uuid", "`single_session_mapping`.`uuid`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.id", "`lcap_user_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.createdTime", "`lcap_user_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.updatedTime", "`lcap_user_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.userId", "`lcap_user_49dec6`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.userName", "`lcap_user_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.password", "`lcap_user_49dec6`.`password`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.phone", "`lcap_user_49dec6`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.email", "`lcap_user_49dec6`.`email`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.displayName", "`lcap_user_49dec6`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.status", "`lcap_user_49dec6`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.source", "`lcap_user_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.directLeaderId", "`lcap_user_49dec6`.`direct_leader_id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.densePhone", "`lcap_user_49dec6`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.openid", "`lcap_user_49dec6`.`openid`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.proPictureUrl", "`lcap_user_49dec6`.`pro_picture_url`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("lCAPUser.insideUser", "`lcap_user_49dec6`.`inside_user`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("id", "`single_session_mapping`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("createdTime", "`single_session_mapping`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("updatedTime", "`single_session_mapping`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("createdBy", "`single_session_mapping`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("updatedBy", "`single_session_mapping`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("content", "`session_content`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("type", "`session_content`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("mediaUrl", "`session_content`.`media_url`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("isUser", "`session_content`.`is_user`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("duration", "`session_content`.`duration`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("editedText", "`session_content`.`edited_text`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("size", "`session_content`.`size`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("title", "`session_content`.`title`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("audioUUid", "`session_content`.`audio_u_uid`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("operationType", "`session_content`.`operation_type`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("sessionId", "`session_content`.`session_id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("userId", "`single_session_mapping`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("modalId", "`session_content`.`modal_id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("contentId", "`single_session_mapping`.`content_id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("uuid", "`single_session_mapping`.`uuid`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("userName", "`lcap_user_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("password", "`lcap_user_49dec6`.`password`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("phone", "`lcap_user_49dec6`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("email", "`lcap_user_49dec6`.`email`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("displayName", "`lcap_user_49dec6`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("status", "`lcap_user_49dec6`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("source", "`lcap_user_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("directLeaderId", "`lcap_user_49dec6`.`direct_leader_id`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("densePhone", "`lcap_user_49dec6`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("openid", "`lcap_user_49dec6`.`openid`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("proPictureUrl", "`lcap_user_49dec6`.`pro_picture_url`");
        orderByParamToColumnMap.get("AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C").put("insideUser", "`lcap_user_49dec6`.`inside_user`");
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
