package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.repository.LoadAddContentTableView_1CustomizeServiceMapper; 
import java.util.HashMap; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import java.util.Map; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CFAD846475378B02037B3764B4FB611; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import org.slf4j.Logger; 
import java.lang.reflect.Field; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LoadAddContentTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadAddContentTableView_1CustomizeServiceMapper loadAddContentTableView_1CustomizeServiceMapper;

    public AnonymousStructure_6CFAD846475378B02037B3764B4FB611 loadAddContentTableView_1(Long page, Long size, String sort, String order, MaterialDetailEntity filter) {
        AnonymousStructure_6CFAD846475378B02037B3764B4FB611 result = new AnonymousStructure_6CFAD846475378B02037B3764B4FB611();
        result = CommonFunctionUtil.createListPage(loadAddContentTableView_1CustomizeServiceMapper.getAnonymousStructure_ABB4C4D44240C031A5892661521ACBAD(filter, page, size, getTableField("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD", sort), order), loadAddContentTableView_1CustomizeServiceMapper.countAnonymousStructure_ABB4C4D44240C031A5892661521ACBAD(filter, page, size, getTableField("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD", sort), order).intValue(), AnonymousStructure_6CFAD846475378B02037B3764B4FB611.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadAddContentTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("materialDetail.id", "`material_detail`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("materialDetail.createdTime", "`material_detail`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("materialDetail.updatedTime", "`material_detail`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("materialDetail.createdBy", "`material_detail`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("materialDetail.updatedBy", "`material_detail`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("materialDetail.materialName", "`material_detail`.`material_name`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("materialDetail.category_id", "`material_detail`.`category_id`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("materialDetail.content", "`material_detail`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("readingMaterialCategory.id", "`reading_material_category`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("readingMaterialCategory.createdTime", "`reading_material_category`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("readingMaterialCategory.updatedTime", "`reading_material_category`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("readingMaterialCategory.createdBy", "`reading_material_category`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("readingMaterialCategory.updatedBy", "`reading_material_category`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("readingMaterialCategory.materialName", "`reading_material_category`.`material_name`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("readingMaterialCategory.category", "`reading_material_category`.`category`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("id", "`reading_material_category`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("createdTime", "`reading_material_category`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("updatedTime", "`reading_material_category`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("createdBy", "`reading_material_category`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("updatedBy", "`reading_material_category`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("materialName", "`reading_material_category`.`material_name`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("category_id", "`material_detail`.`category_id`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("content", "`material_detail`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD").put("category", "`reading_material_category`.`category`");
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
