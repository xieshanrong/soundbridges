package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserModelSetEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9845E89698E0AE3694B6A2AE6E9953CB; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadUserModelTableView_jC_2CustomizeServiceMapper; 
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
public class LoadUserModelTableView_jC_2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadUserModelTableView_jC_2CustomizeServiceMapper loadUserModelTableView_jC_2CustomizeServiceMapper;

    public AnonymousStructure_9845E89698E0AE3694B6A2AE6E9953CB loadUserModelTableView_jC_2(Long page, Long size, String sort, String order, UserModelSetEntity filter) {
        AnonymousStructure_9845E89698E0AE3694B6A2AE6E9953CB result = new AnonymousStructure_9845E89698E0AE3694B6A2AE6E9953CB();
        if (((!Buildins.function().hasValue(filter.userId)) && (!Buildins.function().hasValue(filter.modelId)))) {
            result = null; 
        } else {
            result = Buildins.function().createListPage(loadUserModelTableView_jC_2CustomizeServiceMapper.getAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(filter, page, size, getTableField("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218", sort), order), loadUserModelTableView_jC_2CustomizeServiceMapper.countAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(filter, page, size, getTableField("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218", sort), order).intValue(), AnonymousStructure_9845E89698E0AE3694B6A2AE6E9953CB.class); 
        } 

        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadUserModelTableView_jC_2CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.id", "`user_model_set`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.createdTime", "`user_model_set`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.updatedTime", "`user_model_set`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.createdBy", "`user_model_set`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.updatedBy", "`user_model_set`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.userId", "`user_model_set`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.modelName", "`user_model_set`.`model_name`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.modelId", "`user_model_set`.`model_id`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.isUse", "`user_model_set`.`is_use`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.trainingDataVolume", "`user_model_set`.`training_data_volume`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.trainingModel", "`user_model_set`.`training_model`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.viewed", "`user_model_set`.`viewed`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.accuracyRate", "`user_model_set`.`accuracy_rate`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.startTime", "`user_model_set`.`start_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.taskId", "`user_model_set`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.type", "`user_model_set`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userModelSet.isPersonalModel", "`user_model_set`.`is_personal_model`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("id", "`user_model_set`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("createdTime", "`user_model_set`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("updatedTime", "`user_model_set`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("createdBy", "`user_model_set`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("updatedBy", "`user_model_set`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("userId", "`user_model_set`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("modelName", "`user_model_set`.`model_name`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("modelId", "`user_model_set`.`model_id`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("isUse", "`user_model_set`.`is_use`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("trainingDataVolume", "`user_model_set`.`training_data_volume`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("trainingModel", "`user_model_set`.`training_model`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("viewed", "`user_model_set`.`viewed`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("accuracyRate", "`user_model_set`.`accuracy_rate`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("startTime", "`user_model_set`.`start_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("taskId", "`user_model_set`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("type", "`user_model_set`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_C7DBFAFA163BF982885CE167662EB218").put("isPersonalModel", "`user_model_set`.`is_personal_model`");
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
