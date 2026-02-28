package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_539C401DA2BBC740D479C29D8290495E; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadGuaranteedDeliveryMsgPageTableView_1CustomizeServiceMapper; 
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
public class LoadGuaranteedDeliveryMsgPageTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadGuaranteedDeliveryMsgPageTableView_1CustomizeServiceMapper loadGuaranteedDeliveryMsgPageTableView_1CustomizeServiceMapper;

    public AnonymousStructure_539C401DA2BBC740D479C29D8290495E loadGuaranteedDeliveryMsgPageTableView_1(Long page, Long size, String sort, String order, GuaranteedDeliveryMsgConfigEntity filter) {
        AnonymousStructure_539C401DA2BBC740D479C29D8290495E result = new AnonymousStructure_539C401DA2BBC740D479C29D8290495E();
        result = Buildins.function().createListPage(loadGuaranteedDeliveryMsgPageTableView_1CustomizeServiceMapper.getAnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B(filter, page, size, getTableField("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B", sort), order), loadGuaranteedDeliveryMsgPageTableView_1CustomizeServiceMapper.countAnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B(filter, page, size, getTableField("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B", sort), order).intValue(), AnonymousStructure_539C401DA2BBC740D479C29D8290495E.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadGuaranteedDeliveryMsgPageTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("guaranteedDeliveryMsgConfig.id", "`guaranteed_delivery_msg_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("guaranteedDeliveryMsgConfig.createdTime", "`guaranteed_delivery_msg_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("guaranteedDeliveryMsgConfig.updatedTime", "`guaranteed_delivery_msg_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("guaranteedDeliveryMsgConfig.createdBy", "`guaranteed_delivery_msg_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("guaranteedDeliveryMsgConfig.updatedBy", "`guaranteed_delivery_msg_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("guaranteedDeliveryMsgConfig.templateId", "`guaranteed_delivery_msg_config`.`template_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("guaranteedDeliveryMsgConfig.templateContent", "`guaranteed_delivery_msg_config`.`template_content`");
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("guaranteedDeliveryMsgConfig.status", "`guaranteed_delivery_msg_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("id", "`guaranteed_delivery_msg_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("createdTime", "`guaranteed_delivery_msg_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("updatedTime", "`guaranteed_delivery_msg_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("createdBy", "`guaranteed_delivery_msg_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("updatedBy", "`guaranteed_delivery_msg_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("templateId", "`guaranteed_delivery_msg_config`.`template_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("templateContent", "`guaranteed_delivery_msg_config`.`template_content`");
        orderByParamToColumnMap.get("AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B").put("status", "`guaranteed_delivery_msg_config`.`status`");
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
