package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.AiPrompysParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5ED971AD08AC4731B9915137F8CA5999; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LoadAITrainingTableView_1CustomizeServiceMapper; 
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
public class LoadAITrainingTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoadAITrainingTableView_1CustomizeServiceMapper loadAITrainingTableView_1CustomizeServiceMapper;

    public AnonymousStructure_5ED971AD08AC4731B9915137F8CA5999 loadAITrainingTableView_1(Long page, Long size, String sort, String order, AiPrompysParamStructure filter) {
        String phone = "";
        AnonymousStructure_5ED971AD08AC4731B9915137F8CA5999 result = new AnonymousStructure_5ED971AD08AC4731B9915137F8CA5999();
        if (Buildins.function().hasValue(filter.phone)) {
            phone = aesEncService.aesEnc(filter.phone); 
            filter.phone = phone; 
        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用loadAITrainingTableView_1入参：")).append(Buildins.function().toString(filter)).toString()));
        result = Buildins.function().createListPage(loadAITrainingTableView_1CustomizeServiceMapper.getAnonymousStructure_E13168215C8994274EBF20C1DE2BBF41(filter, page, size, getTableField("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41", sort), order), loadAITrainingTableView_1CustomizeServiceMapper.countAnonymousStructure_E13168215C8994274EBF20C1DE2BBF41(filter, page, size, getTableField("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41", sort), order).intValue(), AnonymousStructure_5ED971AD08AC4731B9915137F8CA5999.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadAITrainingTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.id", "`session_content_a_i`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.createdTime", "`session_content_a_i`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.updatedTime", "`session_content_a_i`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.createdBy", "`session_content_a_i`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.updatedBy", "`session_content_a_i`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.content", "`session_content_a_i`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.type", "`session_content_a_i`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.mediaUrl", "`session_content_a_i`.`media_url`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.isUser", "`session_content_a_i`.`is_user`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.duration", "`session_content_a_i`.`duration`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.size", "`session_content_a_i`.`size`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.userId", "`session_content_a_i`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.isGuiding", "`session_content_a_i`.`is_guiding`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.guide", "`session_content_a_i`.`guide`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.answer", "`session_content_a_i`.`answer`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("sessionContentAI.img", "`session_content_a_i`.`img`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.id", "`lcap_user_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.createdTime", "`lcap_user_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.updatedTime", "`lcap_user_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.userId", "`lcap_user_49dec6`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.userName", "`lcap_user_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.password", "`lcap_user_49dec6`.`password`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.phone", "`lcap_user_49dec6`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.email", "`lcap_user_49dec6`.`email`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.displayName", "`lcap_user_49dec6`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.status", "`lcap_user_49dec6`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.source", "`lcap_user_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.directLeaderId", "`lcap_user_49dec6`.`direct_leader_id`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.densePhone", "`lcap_user_49dec6`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.openid", "`lcap_user_49dec6`.`openid`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.proPictureUrl", "`lcap_user_49dec6`.`pro_picture_url`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("lCAPUser.insideUser", "`lcap_user_49dec6`.`inside_user`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("id", "`session_content_a_i`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("createdTime", "`session_content_a_i`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("updatedTime", "`session_content_a_i`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("createdBy", "`session_content_a_i`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("updatedBy", "`session_content_a_i`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("content", "`session_content_a_i`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("type", "`session_content_a_i`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("mediaUrl", "`session_content_a_i`.`media_url`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("isUser", "`session_content_a_i`.`is_user`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("duration", "`session_content_a_i`.`duration`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("size", "`session_content_a_i`.`size`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("userId", "`session_content_a_i`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("isGuiding", "`session_content_a_i`.`is_guiding`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("guide", "`session_content_a_i`.`guide`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("answer", "`session_content_a_i`.`answer`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("img", "`session_content_a_i`.`img`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("userName", "`lcap_user_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("password", "`lcap_user_49dec6`.`password`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("phone", "`lcap_user_49dec6`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("email", "`lcap_user_49dec6`.`email`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("displayName", "`lcap_user_49dec6`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("status", "`lcap_user_49dec6`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("source", "`lcap_user_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("directLeaderId", "`lcap_user_49dec6`.`direct_leader_id`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("densePhone", "`lcap_user_49dec6`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("openid", "`lcap_user_49dec6`.`openid`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("proPictureUrl", "`lcap_user_49dec6`.`pro_picture_url`");
        orderByParamToColumnMap.get("AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41").put("insideUser", "`lcap_user_49dec6`.`inside_user`");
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
