package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MessageTokenEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A7FBDA2847D4897F4E7A0ED9C49FFA76; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadMesTokenManageTableViewCo1CustomizeServiceMapper; 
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
public class LoadMesTokenManageTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadMesTokenManageTableViewCo1CustomizeServiceMapper loadMesTokenManageTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_A7FBDA2847D4897F4E7A0ED9C49FFA76 loadMesTokenManageTableViewCo1(Long page, Long size, String sort, String order, MessageTokenEntity filter) {
        AnonymousStructure_A7FBDA2847D4897F4E7A0ED9C49FFA76 result = new AnonymousStructure_A7FBDA2847D4897F4E7A0ED9C49FFA76();
        result = Buildins.function().createListPage(loadMesTokenManageTableViewCo1CustomizeServiceMapper.getAnonymousStructure_CA19668DF905895A2D15393D5D4D7D26(filter, page, size, getTableField("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26", sort), order), loadMesTokenManageTableViewCo1CustomizeServiceMapper.countAnonymousStructure_CA19668DF905895A2D15393D5D4D7D26(filter, page, size, getTableField("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26", sort), order).intValue(), AnonymousStructure_A7FBDA2847D4897F4E7A0ED9C49FFA76.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadMesTokenManageTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("messageToken.id", "`message_token`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("messageToken.createdTime", "`message_token`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("messageToken.updatedTime", "`message_token`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("messageToken.createdBy", "`message_token`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("messageToken.updatedBy", "`message_token`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("messageToken.expireTime", "`message_token`.`expire_time`");
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("messageToken.mesToken", "`message_token`.`mes_token`");
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("messageToken.type", "`message_token`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("id", "`message_token`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("createdTime", "`message_token`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("updatedTime", "`message_token`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("createdBy", "`message_token`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("updatedBy", "`message_token`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("expireTime", "`message_token`.`expire_time`");
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("mesToken", "`message_token`.`mes_token`");
        orderByParamToColumnMap.get("AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26").put("type", "`message_token`.`type`");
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
