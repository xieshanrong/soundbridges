package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ActivityResourceAllocationEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F266891DC8422A30BD45487E1507497F; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadActivityResourceAllocationTableViewCo4CustomizeServiceMapper; 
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
public class LoadActivityResourceAllocationTableViewCo4CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadActivityResourceAllocationTableViewCo4CustomizeServiceMapper loadActivityResourceAllocationTableViewCo4CustomizeServiceMapper;

    public AnonymousStructure_F266891DC8422A30BD45487E1507497F loadActivityResourceAllocationTableViewCo4(Long page, Long size, String sort, String order, ActivityResourceAllocationEntity filter) {
        AnonymousStructure_F266891DC8422A30BD45487E1507497F result = new AnonymousStructure_F266891DC8422A30BD45487E1507497F();
        result = Buildins.function().createListPage(loadActivityResourceAllocationTableViewCo4CustomizeServiceMapper.getAnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3(filter, page, size, getTableField("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3", sort), order), loadActivityResourceAllocationTableViewCo4CustomizeServiceMapper.countAnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3(filter, page, size, getTableField("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3", sort), order).intValue(), AnonymousStructure_F266891DC8422A30BD45487E1507497F.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadActivityResourceAllocationTableViewCo4CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.id", "`activity_resource_allocation`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.createdTime", "`activity_resource_allocation`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.updatedTime", "`activity_resource_allocation`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.createdBy", "`activity_resource_allocation`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.updatedBy", "`activity_resource_allocation`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.channelCode", "`activity_resource_allocation`.`channel_code`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.subChannelCode", "`activity_resource_allocation`.`sub_channel_code`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.salesId", "`activity_resource_allocation`.`sales_id`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.salesName", "`activity_resource_allocation`.`sales_name`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.amount", "`activity_resource_allocation`.`amount`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.marketingCode", "`activity_resource_allocation`.`marketing_code`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.prodId", "`activity_resource_allocation`.`prod_id`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.prodName", "`activity_resource_allocation`.`prod_name`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.isUse", "`activity_resource_allocation`.`is_use`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.startTime", "`activity_resource_allocation`.`start_time`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.endTime", "`activity_resource_allocation`.`end_time`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.resourceType", "`activity_resource_allocation`.`resource_type`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.resourceName", "`activity_resource_allocation`.`resource_name`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.quantity", "`activity_resource_allocation`.`quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.sKUName", "`activity_resource_allocation`.`s_k_u_name`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.sKUId", "`activity_resource_allocation`.`s_k_u_id`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.eventTheme", "`activity_resource_allocation`.`event_theme`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.remainingQuantity", "`activity_resource_allocation`.`remaining_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.issuedQuantity", "`activity_resource_allocation`.`issued_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("activityResourceAllocation.version", "`activity_resource_allocation`.`version`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("id", "`activity_resource_allocation`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("createdTime", "`activity_resource_allocation`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("updatedTime", "`activity_resource_allocation`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("createdBy", "`activity_resource_allocation`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("updatedBy", "`activity_resource_allocation`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("channelCode", "`activity_resource_allocation`.`channel_code`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("subChannelCode", "`activity_resource_allocation`.`sub_channel_code`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("salesId", "`activity_resource_allocation`.`sales_id`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("salesName", "`activity_resource_allocation`.`sales_name`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("amount", "`activity_resource_allocation`.`amount`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("marketingCode", "`activity_resource_allocation`.`marketing_code`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("prodId", "`activity_resource_allocation`.`prod_id`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("prodName", "`activity_resource_allocation`.`prod_name`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("isUse", "`activity_resource_allocation`.`is_use`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("startTime", "`activity_resource_allocation`.`start_time`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("endTime", "`activity_resource_allocation`.`end_time`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("resourceType", "`activity_resource_allocation`.`resource_type`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("resourceName", "`activity_resource_allocation`.`resource_name`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("quantity", "`activity_resource_allocation`.`quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("sKUName", "`activity_resource_allocation`.`s_k_u_name`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("sKUId", "`activity_resource_allocation`.`s_k_u_id`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("eventTheme", "`activity_resource_allocation`.`event_theme`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("remainingQuantity", "`activity_resource_allocation`.`remaining_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("issuedQuantity", "`activity_resource_allocation`.`issued_quantity`");
        orderByParamToColumnMap.get("AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3").put("version", "`activity_resource_allocation`.`version`");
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
