package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.BlessingRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5A0035EB8E39700A7F47F72D31769FEB; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadBlessingRecordsPageTableViewCo1CustomizeServiceMapper; 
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
public class LoadBlessingRecordsPageTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadBlessingRecordsPageTableViewCo1CustomizeServiceMapper loadBlessingRecordsPageTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_5A0035EB8E39700A7F47F72D31769FEB loadBlessingRecordsPageTableViewCo1(Long page, Long size, String sort, String order, BlessingRecordsEntity filter) {
        AnonymousStructure_5A0035EB8E39700A7F47F72D31769FEB result = new AnonymousStructure_5A0035EB8E39700A7F47F72D31769FEB();
        result = Buildins.function().createListPage(loadBlessingRecordsPageTableViewCo1CustomizeServiceMapper.getAnonymousStructure_9D129BD40911AE823B57E63CC466FAD8(filter, page, size, getTableField("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8", sort), order), loadBlessingRecordsPageTableViewCo1CustomizeServiceMapper.countAnonymousStructure_9D129BD40911AE823B57E63CC466FAD8(filter, page, size, getTableField("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8", sort), order).intValue(), AnonymousStructure_5A0035EB8E39700A7F47F72D31769FEB.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadBlessingRecordsPageTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.id", "`blessing_records`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.createdTime", "`blessing_records`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.updatedTime", "`blessing_records`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.createdBy", "`blessing_records`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.updatedBy", "`blessing_records`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.userId", "`blessing_records`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.templateId", "`blessing_records`.`template_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.audioId", "`blessing_records`.`audio_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.audioBlessingUrl", "`blessing_records`.`audio_blessing_url`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.h5Url", "`blessing_records`.`h5_url`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.hasShared", "`blessing_records`.`has_shared`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.openCount", "`blessing_records`.`open_count`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.hasRewarded", "`blessing_records`.`has_rewarded`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.expiredTime", "`blessing_records`.`expired_time`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.nickName", "`blessing_records`.`nick_name`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.hasExpired", "`blessing_records`.`has_expired`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("blessingRecords.densePhone", "`blessing_records`.`dense_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("id", "`blessing_records`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("createdTime", "`blessing_records`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("updatedTime", "`blessing_records`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("createdBy", "`blessing_records`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("updatedBy", "`blessing_records`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("userId", "`blessing_records`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("templateId", "`blessing_records`.`template_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("audioId", "`blessing_records`.`audio_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("audioBlessingUrl", "`blessing_records`.`audio_blessing_url`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("h5Url", "`blessing_records`.`h5_url`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("hasShared", "`blessing_records`.`has_shared`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("openCount", "`blessing_records`.`open_count`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("hasRewarded", "`blessing_records`.`has_rewarded`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("expiredTime", "`blessing_records`.`expired_time`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("nickName", "`blessing_records`.`nick_name`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("hasExpired", "`blessing_records`.`has_expired`");
        orderByParamToColumnMap.get("AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8").put("densePhone", "`blessing_records`.`dense_phone`");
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
