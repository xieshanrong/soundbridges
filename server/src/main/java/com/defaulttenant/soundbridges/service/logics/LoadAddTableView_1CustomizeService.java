package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.HashMap; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_31628834DE4EBDB04DBBA2A9984E77B8; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadAddTableView_1CustomizeServiceMapper; 
import java.util.Map; 
import org.slf4j.Logger; 
import java.lang.reflect.Field; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LoadAddTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadAddTableView_1CustomizeServiceMapper loadAddTableView_1CustomizeServiceMapper;

    public AnonymousStructure_31628834DE4EBDB04DBBA2A9984E77B8 loadAddTableView_1(Long page, Long size, String sort, String order, ReadingMaterialCategoryEntity filter) {
        AnonymousStructure_31628834DE4EBDB04DBBA2A9984E77B8 result = new AnonymousStructure_31628834DE4EBDB04DBBA2A9984E77B8();
        result = CommonFunctionUtil.createListPage(loadAddTableView_1CustomizeServiceMapper.getAnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD(filter, page, size, getTableField("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD", sort), order), loadAddTableView_1CustomizeServiceMapper.countAnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD(filter, page, size, getTableField("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD", sort), order).intValue(), AnonymousStructure_31628834DE4EBDB04DBBA2A9984E77B8.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadAddTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD").put("readingMaterialCategory.id", "`reading_material_category`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD").put("readingMaterialCategory.createdTime", "`reading_material_category`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD").put("readingMaterialCategory.updatedTime", "`reading_material_category`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD").put("readingMaterialCategory.createdBy", "`reading_material_category`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD").put("readingMaterialCategory.updatedBy", "`reading_material_category`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD").put("readingMaterialCategory.materialName", "`reading_material_category`.`material_name`");
        orderByParamToColumnMap.get("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD").put("readingMaterialCategory.category", "`reading_material_category`.`category`");
        orderByParamToColumnMap.get("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD").put("id", "`reading_material_category`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD").put("createdTime", "`reading_material_category`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD").put("updatedTime", "`reading_material_category`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD").put("createdBy", "`reading_material_category`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD").put("updatedBy", "`reading_material_category`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD").put("materialName", "`reading_material_category`.`material_name`");
        orderByParamToColumnMap.get("AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD").put("category", "`reading_material_category`.`category`");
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
