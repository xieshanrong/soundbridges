package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_67358E82FED7C115B0C4CFF5066267F3; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadAddContentTableView_1CustomizeServiceMapper; 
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
public class LoadAddContentTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadAddContentTableView_1CustomizeServiceMapper loadAddContentTableView_1CustomizeServiceMapper;

    public AnonymousStructure_67358E82FED7C115B0C4CFF5066267F3 loadAddContentTableView_1(Long page, Long size, String sort, String order, MaterialDetailEntity filter, MaterTypeEnum category, String uerId) {
        AnonymousStructure_67358E82FED7C115B0C4CFF5066267F3 result = new AnonymousStructure_67358E82FED7C115B0C4CFF5066267F3();
        result = Buildins.function().createListPage(loadAddContentTableView_1CustomizeServiceMapper.getAnonymousStructure_15666B645C786AEF0F6313CBBA53889B(filter, page, size, getTableField("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B", sort), category, uerId, order), loadAddContentTableView_1CustomizeServiceMapper.countAnonymousStructure_15666B645C786AEF0F6313CBBA53889B(filter, page, size, getTableField("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B", sort), category, uerId, order).intValue(), AnonymousStructure_67358E82FED7C115B0C4CFF5066267F3.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadAddContentTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("materialDetail.id", "`material_detail`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("materialDetail.createdTime", "`material_detail`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("materialDetail.updatedTime", "`material_detail`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("materialDetail.createdBy", "`material_detail`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("materialDetail.updatedBy", "`material_detail`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("materialDetail.materialName", "`material_detail`.`material_name`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("materialDetail.category_id", "`material_detail`.`category_id`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("materialDetail.content", "`material_detail`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("materialDetail.pinyin", "`material_detail`.`pinyin`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("readingMaterialCategory.id", "`reading_material_category`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("readingMaterialCategory.createdTime", "`reading_material_category`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("readingMaterialCategory.updatedTime", "`reading_material_category`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("readingMaterialCategory.createdBy", "`reading_material_category`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("readingMaterialCategory.updatedBy", "`reading_material_category`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("readingMaterialCategory.materialName", "`reading_material_category`.`material_name`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("readingMaterialCategory.category", "`reading_material_category`.`category`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("readingMaterialCategory.cover1", "`reading_material_category`.`cover1`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("readingMaterialCategory.cover2", "`reading_material_category`.`cover2`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("readingMaterialCategory.cover3", "`reading_material_category`.`cover3`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("readingMaterialCategory.createUserId", "`reading_material_category`.`create_user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("readingMaterialCategory.materialConfigId", "`reading_material_category`.`material_config_id`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("id", "`reading_material_category`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("createdTime", "`reading_material_category`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("updatedTime", "`reading_material_category`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("createdBy", "`reading_material_category`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("updatedBy", "`reading_material_category`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("materialName", "`reading_material_category`.`material_name`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("category_id", "`material_detail`.`category_id`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("content", "`material_detail`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("pinyin", "`material_detail`.`pinyin`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("category", "`reading_material_category`.`category`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("cover1", "`reading_material_category`.`cover1`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("cover2", "`reading_material_category`.`cover2`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("cover3", "`reading_material_category`.`cover3`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("createUserId", "`reading_material_category`.`create_user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_15666B645C786AEF0F6313CBBA53889B").put("materialConfigId", "`reading_material_category`.`material_config_id`");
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
