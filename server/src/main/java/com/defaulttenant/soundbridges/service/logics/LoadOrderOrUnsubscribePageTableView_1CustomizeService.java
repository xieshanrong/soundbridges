package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.HashMap; 
import com.defaulttenant.soundbridges.domain.entities.NewCallSubscriptionsEntity; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_62850D0C9665C27EE080B4D12EFA7FE0; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import java.util.Map; 
import org.slf4j.Logger; 
import java.lang.reflect.Field; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.repository.LoadOrderOrUnsubscribePageTableView_1CustomizeServiceMapper; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LoadOrderOrUnsubscribePageTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadOrderOrUnsubscribePageTableView_1CustomizeServiceMapper loadOrderOrUnsubscribePageTableView_1CustomizeServiceMapper;

    public AnonymousStructure_62850D0C9665C27EE080B4D12EFA7FE0 loadOrderOrUnsubscribePageTableView_1(Long page, Long size, String sort, String order, NewCallSubscriptionsEntity filter) {
        AnonymousStructure_62850D0C9665C27EE080B4D12EFA7FE0 result = new AnonymousStructure_62850D0C9665C27EE080B4D12EFA7FE0();
        result = CommonFunctionUtil.createListPage(loadOrderOrUnsubscribePageTableView_1CustomizeServiceMapper.getAnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413(filter, page, size, getTableField("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413", sort), order), loadOrderOrUnsubscribePageTableView_1CustomizeServiceMapper.countAnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413(filter, page, size, getTableField("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413", sort), order).intValue(), AnonymousStructure_62850D0C9665C27EE080B4D12EFA7FE0.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadOrderOrUnsubscribePageTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("newCallSubscriptions.id", "`new_call_subscriptions`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("newCallSubscriptions.createdTime", "`new_call_subscriptions`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("newCallSubscriptions.updatedTime", "`new_call_subscriptions`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("newCallSubscriptions.createdBy", "`new_call_subscriptions`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("newCallSubscriptions.updatedBy", "`new_call_subscriptions`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("newCallSubscriptions.phoneStr", "`new_call_subscriptions`.`phone_str`");
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("newCallSubscriptions.openTime", "`new_call_subscriptions`.`open_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("newCallSubscriptions.openStatusStr", "`new_call_subscriptions`.`open_status_str`");
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("id", "`new_call_subscriptions`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("createdTime", "`new_call_subscriptions`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("updatedTime", "`new_call_subscriptions`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("createdBy", "`new_call_subscriptions`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("updatedBy", "`new_call_subscriptions`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("phoneStr", "`new_call_subscriptions`.`phone_str`");
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("openTime", "`new_call_subscriptions`.`open_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413").put("openStatusStr", "`new_call_subscriptions`.`open_status_str`");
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
