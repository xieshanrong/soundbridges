package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0D481784FCAEE61959C070C0762DA0DA; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadAddTableView_1CustomizeServiceMapper; 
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
public class LoadAddTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadAddTableView_1CustomizeServiceMapper loadAddTableView_1CustomizeServiceMapper;

    public AnonymousStructure_0D481784FCAEE61959C070C0762DA0DA loadAddTableView_1(Long page, Long size, String sort, String order, ReadingMaterialCategoryEntity filter) {
        AnonymousStructure_0D481784FCAEE61959C070C0762DA0DA result = new AnonymousStructure_0D481784FCAEE61959C070C0762DA0DA();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("loadAddTableView_1入参：")).append(Buildins.function().toString(size)).append(Buildins.function().toString(page)).append(Buildins.function().toString(sort)).append(Buildins.function().toString(order)).append(Buildins.function().toString(filter)).append(Buildins.function().toString(result)).toString()));
        result = Buildins.function().createListPage(loadAddTableView_1CustomizeServiceMapper.getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(filter, page, size, getTableField("AnonymousStructure_6F63874E5254098CE6BE239F4764C933", sort), order), loadAddTableView_1CustomizeServiceMapper.countAnonymousStructure_6F63874E5254098CE6BE239F4764C933(filter, page, size, getTableField("AnonymousStructure_6F63874E5254098CE6BE239F4764C933", sort), order).intValue(), AnonymousStructure_0D481784FCAEE61959C070C0762DA0DA.class); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("loadAddTableView_1入参：")).append(Buildins.function().toString(size)).append(Buildins.function().toString(page)).append(Buildins.function().toString(sort)).append(Buildins.function().toString(order)).append(Buildins.function().toString(filter)).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadAddTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_6F63874E5254098CE6BE239F4764C933", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("readingMaterialCategory.id", "`reading_material_category`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("readingMaterialCategory.createdTime", "`reading_material_category`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("readingMaterialCategory.updatedTime", "`reading_material_category`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("readingMaterialCategory.createdBy", "`reading_material_category`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("readingMaterialCategory.updatedBy", "`reading_material_category`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("readingMaterialCategory.materialName", "`reading_material_category`.`material_name`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("readingMaterialCategory.category", "`reading_material_category`.`category`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("readingMaterialCategory.cover1", "`reading_material_category`.`cover1`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("readingMaterialCategory.cover2", "`reading_material_category`.`cover2`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("readingMaterialCategory.cover3", "`reading_material_category`.`cover3`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("readingMaterialCategory.createUserId", "`reading_material_category`.`create_user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("readingMaterialCategory.materialConfigId", "`reading_material_category`.`material_config_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("id", "`reading_material_category`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("createdTime", "`reading_material_category`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("updatedTime", "`reading_material_category`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("createdBy", "`reading_material_category`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("updatedBy", "`reading_material_category`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("materialName", "`reading_material_category`.`material_name`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("category", "`reading_material_category`.`category`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("cover1", "`reading_material_category`.`cover1`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("cover2", "`reading_material_category`.`cover2`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("cover3", "`reading_material_category`.`cover3`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("createUserId", "`reading_material_category`.`create_user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6F63874E5254098CE6BE239F4764C933").put("materialConfigId", "`reading_material_category`.`material_config_id`");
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
