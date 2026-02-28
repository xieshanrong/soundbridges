package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.TimbreSynthesisWhitelistEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F451F9235E3A7DA2F9E2332E46941E68; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadTimbreSynthesisWhitelistTableViewCo1CustomizeServiceMapper; 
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
public class LoadTimbreSynthesisWhitelistTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadTimbreSynthesisWhitelistTableViewCo1CustomizeServiceMapper loadTimbreSynthesisWhitelistTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_F451F9235E3A7DA2F9E2332E46941E68 loadTimbreSynthesisWhitelistTableViewCo1(Long page, Long size, String sort, String order, TimbreSynthesisWhitelistEntity filter) {
        AnonymousStructure_F451F9235E3A7DA2F9E2332E46941E68 result = new AnonymousStructure_F451F9235E3A7DA2F9E2332E46941E68();
        result = Buildins.function().createListPage(loadTimbreSynthesisWhitelistTableViewCo1CustomizeServiceMapper.getAnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65(filter, page, size, getTableField("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65", sort), order), loadTimbreSynthesisWhitelistTableViewCo1CustomizeServiceMapper.countAnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65(filter, page, size, getTableField("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65", sort), order).intValue(), AnonymousStructure_F451F9235E3A7DA2F9E2332E46941E68.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadTimbreSynthesisWhitelistTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65").put("timbreSynthesisWhitelist.id", "`timbre_synthesis_whitelist`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65").put("timbreSynthesisWhitelist.createdTime", "`timbre_synthesis_whitelist`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65").put("timbreSynthesisWhitelist.updatedTime", "`timbre_synthesis_whitelist`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65").put("timbreSynthesisWhitelist.createdBy", "`timbre_synthesis_whitelist`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65").put("timbreSynthesisWhitelist.updatedBy", "`timbre_synthesis_whitelist`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65").put("timbreSynthesisWhitelist.userPhone", "`timbre_synthesis_whitelist`.`user_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65").put("timbreSynthesisWhitelist.isEnable", "`timbre_synthesis_whitelist`.`is_enable`");
        orderByParamToColumnMap.get("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65").put("id", "`timbre_synthesis_whitelist`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65").put("createdTime", "`timbre_synthesis_whitelist`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65").put("updatedTime", "`timbre_synthesis_whitelist`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65").put("createdBy", "`timbre_synthesis_whitelist`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65").put("updatedBy", "`timbre_synthesis_whitelist`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65").put("userPhone", "`timbre_synthesis_whitelist`.`user_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65").put("isEnable", "`timbre_synthesis_whitelist`.`is_enable`");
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
