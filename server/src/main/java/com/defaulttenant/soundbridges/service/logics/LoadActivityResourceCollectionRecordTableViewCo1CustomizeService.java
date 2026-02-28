package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ActivityResourceCollectionRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_869DCF63AE9DA184A3B21B178DB2158F; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadActivityResourceCollectionRecordTableViewCo1CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.lang.reflect.Field; 
import java.time.ZonedDateTime; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadActivityResourceCollectionRecordTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadActivityResourceCollectionRecordTableViewCo1CustomizeServiceMapper loadActivityResourceCollectionRecordTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_869DCF63AE9DA184A3B21B178DB2158F loadActivityResourceCollectionRecordTableViewCo1(Long page, Long size, String sort, String order, ActivityResourceCollectionRecordEntity filter, ZonedDateTime EndTime, ZonedDateTime StartTime) {
        AnonymousStructure_869DCF63AE9DA184A3B21B178DB2158F result = new AnonymousStructure_869DCF63AE9DA184A3B21B178DB2158F();
        result = Buildins.function().createListPage(loadActivityResourceCollectionRecordTableViewCo1CustomizeServiceMapper.getAnonymousStructure_23298E78E8E4E79FB457E79A7280F20D(filter, EndTime, page, size, StartTime, getTableField("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D", sort), order), loadActivityResourceCollectionRecordTableViewCo1CustomizeServiceMapper.countAnonymousStructure_23298E78E8E4E79FB457E79A7280F20D(filter, EndTime, page, size, StartTime, getTableField("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D", sort), order).intValue(), AnonymousStructure_869DCF63AE9DA184A3B21B178DB2158F.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadActivityResourceCollectionRecordTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.id", "`activity_resource_collection_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.createdTime", "`activity_resource_collection_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.updatedTime", "`activity_resource_collection_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.createdBy", "`activity_resource_collection_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.updatedBy", "`activity_resource_collection_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.userId", "`activity_resource_collection_record`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.activityResourceId", "`activity_resource_collection_record`.`activity_resource_id`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.claimStatus", "`activity_resource_collection_record`.`claim_status`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.resultTime", "`activity_resource_collection_record`.`result_time`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.taskId", "`activity_resource_collection_record`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.taskStageId", "`activity_resource_collection_record`.`task_stage_id`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.channelNo", "`activity_resource_collection_record`.`channel_no`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.orderNo", "`activity_resource_collection_record`.`order_no`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.soundRewardId", "`activity_resource_collection_record`.`sound_reward_id`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.statusMsg", "`activity_resource_collection_record`.`status_msg`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.status", "`activity_resource_collection_record`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.requestParameter", "`activity_resource_collection_record`.`request_parameter`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.responseParameter", "`activity_resource_collection_record`.`response_parameter`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.type", "`activity_resource_collection_record`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceCollectionRecord.orderCallback", "`activity_resource_collection_record`.`order_callback`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("id", "`activity_resource_collection_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("createdTime", "`activity_resource_collection_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("updatedTime", "`activity_resource_collection_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("createdBy", "`activity_resource_collection_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("updatedBy", "`activity_resource_collection_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("userId", "`activity_resource_collection_record`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("activityResourceId", "`activity_resource_collection_record`.`activity_resource_id`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("claimStatus", "`activity_resource_collection_record`.`claim_status`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("resultTime", "`activity_resource_collection_record`.`result_time`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("taskId", "`activity_resource_collection_record`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("taskStageId", "`activity_resource_collection_record`.`task_stage_id`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("channelNo", "`activity_resource_collection_record`.`channel_no`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("orderNo", "`activity_resource_collection_record`.`order_no`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("soundRewardId", "`activity_resource_collection_record`.`sound_reward_id`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("statusMsg", "`activity_resource_collection_record`.`status_msg`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("status", "`activity_resource_collection_record`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("requestParameter", "`activity_resource_collection_record`.`request_parameter`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("responseParameter", "`activity_resource_collection_record`.`response_parameter`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("type", "`activity_resource_collection_record`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D").put("orderCallback", "`activity_resource_collection_record`.`order_callback`");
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
