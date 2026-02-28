package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.WhiteListFilterStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7DF0AA99FAABD036E45CABE710288698; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadWhiteListManagementTableViewCo3CustomizeServiceMapper; 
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
public class LoadWhiteListManagementTableViewCo3CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadWhiteListManagementTableViewCo3CustomizeServiceMapper loadWhiteListManagementTableViewCo3CustomizeServiceMapper;

    public AnonymousStructure_7DF0AA99FAABD036E45CABE710288698 loadWhiteListManagementTableViewCo3(Long page, Long size, String sort, String order, WhiteListFilterStructure filter) {
        AnonymousStructure_7DF0AA99FAABD036E45CABE710288698 result = new AnonymousStructure_7DF0AA99FAABD036E45CABE710288698();
        result = Buildins.function().createListPage(loadWhiteListManagementTableViewCo3CustomizeServiceMapper.getAnonymousStructure_561448624BFD232B06AC08323D0C5E2B(filter, page, size, getTableField("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B", sort), order), loadWhiteListManagementTableViewCo3CustomizeServiceMapper.countAnonymousStructure_561448624BFD232B06AC08323D0C5E2B(filter, page, size, getTableField("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B", sort), order).intValue(), AnonymousStructure_7DF0AA99FAABD036E45CABE710288698.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadWhiteListManagementTableViewCo3CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("whiteListManagement.id", "`white_list_management`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("whiteListManagement.createdTime", "`white_list_management`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("whiteListManagement.updatedTime", "`white_list_management`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("whiteListManagement.createdBy", "`white_list_management`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("whiteListManagement.updatedBy", "`white_list_management`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("whiteListManagement.phone", "`white_list_management`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("whiteListManagement.functionConfigId", "`white_list_management`.`function_config_id`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("whiteListManagement.status", "`white_list_management`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("whiteListManagement.phoneNumber", "`white_list_management`.`phone_number`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("functionIdConfig.id", "`function_id_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("functionIdConfig.createdTime", "`function_id_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("functionIdConfig.updatedTime", "`function_id_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("functionIdConfig.createdBy", "`function_id_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("functionIdConfig.updatedBy", "`function_id_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("functionIdConfig.functionId", "`function_id_config`.`function_id`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("functionIdConfig.functionName", "`function_id_config`.`function_name`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("functionIdConfig.functionStatus", "`function_id_config`.`function_status`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("id", "`white_list_management`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("createdTime", "`white_list_management`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("updatedTime", "`white_list_management`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("createdBy", "`white_list_management`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("updatedBy", "`white_list_management`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("phone", "`white_list_management`.`phone`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("functionConfigId", "`white_list_management`.`function_config_id`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("status", "`white_list_management`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("phoneNumber", "`white_list_management`.`phone_number`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("functionId", "`function_id_config`.`function_id`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("functionName", "`function_id_config`.`function_name`");
        orderByParamToColumnMap.get("AnonymousStructure_561448624BFD232B06AC08323D0C5E2B").put("functionStatus", "`function_id_config`.`function_status`");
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
