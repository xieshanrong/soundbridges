package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadUserManagementTableViewCo2CustomizeServiceMapper; 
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
public class LoadUserManagementTableViewCo2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadUserManagementTableViewCo2CustomizeServiceMapper loadUserManagementTableViewCo2CustomizeServiceMapper;

    public AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E loadUserManagementTableViewCo2(Long page, Long size, String sort, String order, LCAPUser filter) {
        AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E result = new AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E();
        result = Buildins.function().createListPage(loadUserManagementTableViewCo2CustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(filter, page, size, getTableField("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C", sort), order), loadUserManagementTableViewCo2CustomizeServiceMapper.countAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(filter, page, size, getTableField("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C", sort), order).intValue(), AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadUserManagementTableViewCo2CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.id", "`lcap_user_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.createdTime", "`lcap_user_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.updatedTime", "`lcap_user_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.userId", "`lcap_user_49dec6`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.userName", "`lcap_user_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.password", "`lcap_user_49dec6`.`password`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.phone", "`lcap_user_49dec6`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.email", "`lcap_user_49dec6`.`email`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.displayName", "`lcap_user_49dec6`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.status", "`lcap_user_49dec6`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.source", "`lcap_user_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.directLeaderId", "`lcap_user_49dec6`.`direct_leader_id`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.densePhone", "`lcap_user_49dec6`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.openid", "`lcap_user_49dec6`.`openid`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.proPictureUrl", "`lcap_user_49dec6`.`pro_picture_url`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("lCAPUser.insideUser", "`lcap_user_49dec6`.`inside_user`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("id", "`lcap_user_49dec6`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("createdTime", "`lcap_user_49dec6`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("updatedTime", "`lcap_user_49dec6`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("userId", "`lcap_user_49dec6`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("userName", "`lcap_user_49dec6`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("password", "`lcap_user_49dec6`.`password`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("phone", "`lcap_user_49dec6`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("email", "`lcap_user_49dec6`.`email`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("displayName", "`lcap_user_49dec6`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("status", "`lcap_user_49dec6`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("source", "`lcap_user_49dec6`.`source`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("directLeaderId", "`lcap_user_49dec6`.`direct_leader_id`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("densePhone", "`lcap_user_49dec6`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("openid", "`lcap_user_49dec6`.`openid`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("proPictureUrl", "`lcap_user_49dec6`.`pro_picture_url`");
        orderByParamToColumnMap.get("AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C").put("insideUser", "`lcap_user_49dec6`.`inside_user`");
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
