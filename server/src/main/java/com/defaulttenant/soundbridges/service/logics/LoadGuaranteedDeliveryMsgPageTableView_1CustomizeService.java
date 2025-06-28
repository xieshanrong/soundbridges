package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.HashMap; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgConfigEntity; 
import java.util.Map; 
import org.slf4j.Logger; 
import java.lang.reflect.Field; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.LoadGuaranteedDeliveryMsgPageTableView_1CustomizeServiceMapper; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_EC3E0F01B40FB41D94437C7FD05D7CAE; 

@Service
public class LoadGuaranteedDeliveryMsgPageTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadGuaranteedDeliveryMsgPageTableView_1CustomizeServiceMapper loadGuaranteedDeliveryMsgPageTableView_1CustomizeServiceMapper;

    public AnonymousStructure_EC3E0F01B40FB41D94437C7FD05D7CAE loadGuaranteedDeliveryMsgPageTableView_1(Long page, Long size, String sort, String order, GuaranteedDeliveryMsgConfigEntity filter) {
        AnonymousStructure_EC3E0F01B40FB41D94437C7FD05D7CAE result = new AnonymousStructure_EC3E0F01B40FB41D94437C7FD05D7CAE();
        result = CommonFunctionUtil.createListPage(loadGuaranteedDeliveryMsgPageTableView_1CustomizeServiceMapper.getAnonymousStructure_6818B345DFAAE4F5A467698E72CBE081(filter, page, size, getTableField("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081", sort), order), loadGuaranteedDeliveryMsgPageTableView_1CustomizeServiceMapper.countAnonymousStructure_6818B345DFAAE4F5A467698E72CBE081(filter, page, size, getTableField("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081", sort), order).intValue(), AnonymousStructure_EC3E0F01B40FB41D94437C7FD05D7CAE.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadGuaranteedDeliveryMsgPageTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("guaranteedDeliveryMsgConfig.id", "`guaranteed_delivery_msg_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("guaranteedDeliveryMsgConfig.createdTime", "`guaranteed_delivery_msg_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("guaranteedDeliveryMsgConfig.updatedTime", "`guaranteed_delivery_msg_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("guaranteedDeliveryMsgConfig.createdBy", "`guaranteed_delivery_msg_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("guaranteedDeliveryMsgConfig.updatedBy", "`guaranteed_delivery_msg_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("guaranteedDeliveryMsgConfig.templateId", "`guaranteed_delivery_msg_config`.`template_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("guaranteedDeliveryMsgConfig.templateContent", "`guaranteed_delivery_msg_config`.`template_content`");
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("guaranteedDeliveryMsgConfig.status", "`guaranteed_delivery_msg_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("id", "`guaranteed_delivery_msg_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("createdTime", "`guaranteed_delivery_msg_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("updatedTime", "`guaranteed_delivery_msg_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("createdBy", "`guaranteed_delivery_msg_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("updatedBy", "`guaranteed_delivery_msg_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("templateId", "`guaranteed_delivery_msg_config`.`template_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("templateContent", "`guaranteed_delivery_msg_config`.`template_content`");
        orderByParamToColumnMap.get("AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081").put("status", "`guaranteed_delivery_msg_config`.`status`");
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
            T cloneObj = CommonFunctionUtil.clone(obj); 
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
