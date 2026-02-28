package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.FunctionIdConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_229BBBAF8D02D359C8478E7416ACCEA4; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadFunctionIdConfigPageTableViewCo2CustomizeServiceMapper; 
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
public class LoadFunctionIdConfigPageTableViewCo2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadFunctionIdConfigPageTableViewCo2CustomizeServiceMapper loadFunctionIdConfigPageTableViewCo2CustomizeServiceMapper;

    public AnonymousStructure_229BBBAF8D02D359C8478E7416ACCEA4 loadFunctionIdConfigPageTableViewCo2(Long page, Long size, String sort, String order, FunctionIdConfigEntity filter, ZonedDateTime createdStartTime, ZonedDateTime createdEndTime, ZonedDateTime updatedStartTime, ZonedDateTime updatedEndTime) {
        AnonymousStructure_229BBBAF8D02D359C8478E7416ACCEA4 result = new AnonymousStructure_229BBBAF8D02D359C8478E7416ACCEA4();
        result = Buildins.function().createListPage(loadFunctionIdConfigPageTableViewCo2CustomizeServiceMapper.getAnonymousStructure_1392EE34756A65CE34E6937EC6676E39(filter, createdStartTime, createdEndTime, updatedStartTime, page, size, updatedEndTime, getTableField("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39", sort), order), loadFunctionIdConfigPageTableViewCo2CustomizeServiceMapper.countAnonymousStructure_1392EE34756A65CE34E6937EC6676E39(filter, createdStartTime, createdEndTime, updatedStartTime, page, size, updatedEndTime, getTableField("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39", sort), order).intValue(), AnonymousStructure_229BBBAF8D02D359C8478E7416ACCEA4.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadFunctionIdConfigPageTableViewCo2CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("functionIdConfig.id", "`function_id_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("functionIdConfig.createdTime", "`function_id_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("functionIdConfig.updatedTime", "`function_id_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("functionIdConfig.createdBy", "`function_id_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("functionIdConfig.updatedBy", "`function_id_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("functionIdConfig.functionId", "`function_id_config`.`function_id`");
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("functionIdConfig.functionName", "`function_id_config`.`function_name`");
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("functionIdConfig.functionStatus", "`function_id_config`.`function_status`");
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("id", "`function_id_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("createdTime", "`function_id_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("updatedTime", "`function_id_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("createdBy", "`function_id_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("updatedBy", "`function_id_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("functionId", "`function_id_config`.`function_id`");
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("functionName", "`function_id_config`.`function_name`");
        orderByParamToColumnMap.get("AnonymousStructure_1392EE34756A65CE34E6937EC6676E39").put("functionStatus", "`function_id_config`.`function_status`");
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
