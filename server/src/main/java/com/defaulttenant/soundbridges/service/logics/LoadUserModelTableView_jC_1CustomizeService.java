package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B7816611A8AF5D0782FE0033934876F2; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LoadUserModelTableView_jC_1CustomizeServiceMapper; 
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
public class LoadUserModelTableView_jC_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoadUserModelTableView_jC_1CustomizeServiceMapper loadUserModelTableView_jC_1CustomizeServiceMapper;

    public AnonymousStructure_B7816611A8AF5D0782FE0033934876F2 loadUserModelTableView_jC_1(Long page, Long size, String sort, String order, LCAPUser filter, String modelId) {
        AnonymousStructure_B7816611A8AF5D0782FE0033934876F2 result = new AnonymousStructure_B7816611A8AF5D0782FE0033934876F2();
        if (Buildins.function().hasValue(filter.phone)) {
            filter.phone = aesEncService.aesEnc(filter.phone); 
        } else {
        } 

        if (Buildins.function().hasValue(modelId)) {
            result = Buildins.function().createListPage(loadUserModelTableView_jC_1CustomizeServiceMapper.getAnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B(filter, modelId, page, size, getTableField("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B", sort), order), loadUserModelTableView_jC_1CustomizeServiceMapper.countAnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B(filter, modelId, page, size, getTableField("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B", sort), order).intValue(), AnonymousStructure_B7816611A8AF5D0782FE0033934876F2.class); 
        } else {
            result = Buildins.function().createListPage(loadUserModelTableView_jC_1CustomizeServiceMapper.getAnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B1(filter, page, size, getTableField("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B", sort), order), loadUserModelTableView_jC_1CustomizeServiceMapper.countAnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B1(filter, page, size, getTableField("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B", sort), order).intValue(), AnonymousStructure_B7816611A8AF5D0782FE0033934876F2.class); 
        } 

        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadUserModelTableView_jC_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.id", "`lcap_user_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.createdTime", "`lcap_user_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.updatedTime", "`lcap_user_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.userId", "`lcap_user_49dec6`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.userName", "`lcap_user_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.password", "`lcap_user_49dec6`.`password`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.phone", "`lcap_user_49dec6`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.email", "`lcap_user_49dec6`.`email`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.displayName", "`lcap_user_49dec6`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.status", "`lcap_user_49dec6`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.source", "`lcap_user_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.directLeaderId", "`lcap_user_49dec6`.`direct_leader_id`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.densePhone", "`lcap_user_49dec6`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.openid", "`lcap_user_49dec6`.`openid`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.proPictureUrl", "`lcap_user_49dec6`.`pro_picture_url`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("lCAPUser.insideUser", "`lcap_user_49dec6`.`inside_user`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("id", "`lcap_user_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("createdTime", "`lcap_user_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("updatedTime", "`lcap_user_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("userId", "`lcap_user_49dec6`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("userName", "`lcap_user_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("password", "`lcap_user_49dec6`.`password`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("phone", "`lcap_user_49dec6`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("email", "`lcap_user_49dec6`.`email`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("displayName", "`lcap_user_49dec6`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("status", "`lcap_user_49dec6`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("source", "`lcap_user_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("directLeaderId", "`lcap_user_49dec6`.`direct_leader_id`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("densePhone", "`lcap_user_49dec6`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("openid", "`lcap_user_49dec6`.`openid`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("proPictureUrl", "`lcap_user_49dec6`.`pro_picture_url`");
        orderByParamToColumnMap.get("AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B").put("insideUser", "`lcap_user_49dec6`.`inside_user`");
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
