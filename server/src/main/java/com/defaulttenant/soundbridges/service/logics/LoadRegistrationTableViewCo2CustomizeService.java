package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.RegistrationEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F415A91C313274E66CD7DC26C87A35C3; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadRegistrationTableViewCo2CustomizeServiceMapper; 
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
public class LoadRegistrationTableViewCo2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadRegistrationTableViewCo2CustomizeServiceMapper loadRegistrationTableViewCo2CustomizeServiceMapper;

    public AnonymousStructure_F415A91C313274E66CD7DC26C87A35C3 loadRegistrationTableViewCo2(Long page, Long size, String sort, String order, RegistrationEntity filter) {
        AnonymousStructure_F415A91C313274E66CD7DC26C87A35C3 result = new AnonymousStructure_F415A91C313274E66CD7DC26C87A35C3();
        result = Buildins.function().createListPage(loadRegistrationTableViewCo2CustomizeServiceMapper.getAnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED(filter, page, size, getTableField("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED", sort), order), loadRegistrationTableViewCo2CustomizeServiceMapper.countAnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED(filter, page, size, getTableField("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED", sort), order).intValue(), AnonymousStructure_F415A91C313274E66CD7DC26C87A35C3.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadRegistrationTableViewCo2CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("registration.id", "`registration`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("registration.createdTime", "`registration`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("registration.updatedTime", "`registration`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("registration.createdBy", "`registration`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("registration.updatedBy", "`registration`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("registration.userid", "`registration`.`userid`");
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("registration.denseNumber", "`registration`.`dense_number`");
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("registration.userNumber", "`registration`.`user_number`");
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("id", "`registration`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("createdTime", "`registration`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("updatedTime", "`registration`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("createdBy", "`registration`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("updatedBy", "`registration`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("userid", "`registration`.`userid`");
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("denseNumber", "`registration`.`dense_number`");
        orderByParamToColumnMap.get("AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED").put("userNumber", "`registration`.`user_number`");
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
