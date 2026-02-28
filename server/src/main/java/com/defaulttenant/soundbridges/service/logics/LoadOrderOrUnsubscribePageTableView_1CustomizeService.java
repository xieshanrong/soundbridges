package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.NewCallSubscriptionsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C4C39779D08F48CD93299D7261C72327; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadOrderOrUnsubscribePageTableView_1CustomizeServiceMapper; 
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
public class LoadOrderOrUnsubscribePageTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadOrderOrUnsubscribePageTableView_1CustomizeServiceMapper loadOrderOrUnsubscribePageTableView_1CustomizeServiceMapper;

    public AnonymousStructure_C4C39779D08F48CD93299D7261C72327 loadOrderOrUnsubscribePageTableView_1(Long page, Long size, String sort, String order, NewCallSubscriptionsEntity filter) {
        AnonymousStructure_C4C39779D08F48CD93299D7261C72327 result = new AnonymousStructure_C4C39779D08F48CD93299D7261C72327();
        result = Buildins.function().createListPage(loadOrderOrUnsubscribePageTableView_1CustomizeServiceMapper.getAnonymousStructure_F3238B9725B99D9196B36BC500B51881(filter, page, size, getTableField("AnonymousStructure_F3238B9725B99D9196B36BC500B51881", sort), order), loadOrderOrUnsubscribePageTableView_1CustomizeServiceMapper.countAnonymousStructure_F3238B9725B99D9196B36BC500B51881(filter, page, size, getTableField("AnonymousStructure_F3238B9725B99D9196B36BC500B51881", sort), order).intValue(), AnonymousStructure_C4C39779D08F48CD93299D7261C72327.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadOrderOrUnsubscribePageTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_F3238B9725B99D9196B36BC500B51881", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("newCallSubscriptions.id", "`new_call_subscriptions`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("newCallSubscriptions.createdTime", "`new_call_subscriptions`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("newCallSubscriptions.updatedTime", "`new_call_subscriptions`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("newCallSubscriptions.createdBy", "`new_call_subscriptions`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("newCallSubscriptions.updatedBy", "`new_call_subscriptions`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("newCallSubscriptions.phoneStr", "`new_call_subscriptions`.`phone_str`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("newCallSubscriptions.openTime", "`new_call_subscriptions`.`open_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("newCallSubscriptions.openStatusStr", "`new_call_subscriptions`.`open_status_str`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("newCallSubscriptions.expirationDate", "`new_call_subscriptions`.`expiration_date`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("newCallSubscriptions.direction", "`new_call_subscriptions`.`direction`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("id", "`new_call_subscriptions`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("createdTime", "`new_call_subscriptions`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("updatedTime", "`new_call_subscriptions`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("createdBy", "`new_call_subscriptions`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("updatedBy", "`new_call_subscriptions`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("phoneStr", "`new_call_subscriptions`.`phone_str`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("openTime", "`new_call_subscriptions`.`open_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("openStatusStr", "`new_call_subscriptions`.`open_status_str`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("expirationDate", "`new_call_subscriptions`.`expiration_date`");
        orderByParamToColumnMap.get("AnonymousStructure_F3238B9725B99D9196B36BC500B51881").put("direction", "`new_call_subscriptions`.`direction`");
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
