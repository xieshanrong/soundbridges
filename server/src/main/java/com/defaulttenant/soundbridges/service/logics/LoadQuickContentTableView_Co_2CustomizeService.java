package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.QuickCateContentEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_68CAEE8385EC930A8766802A83849DCC; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadQuickContentTableView_Co_2CustomizeServiceMapper; 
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
public class LoadQuickContentTableView_Co_2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadQuickContentTableView_Co_2CustomizeServiceMapper loadQuickContentTableView_Co_2CustomizeServiceMapper;

    public AnonymousStructure_68CAEE8385EC930A8766802A83849DCC loadQuickContentTableView_Co_2(Long page, Long size, String sort, String order, QuickCateContentEntity filter) {
        AnonymousStructure_68CAEE8385EC930A8766802A83849DCC result = new AnonymousStructure_68CAEE8385EC930A8766802A83849DCC();
        result = Buildins.function().createListPage(loadQuickContentTableView_Co_2CustomizeServiceMapper.getAnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A(filter, page, size, getTableField("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A", sort), order), loadQuickContentTableView_Co_2CustomizeServiceMapper.countAnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A(filter, page, size, getTableField("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A", sort), order).intValue(), AnonymousStructure_68CAEE8385EC930A8766802A83849DCC.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadQuickContentTableView_Co_2CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("quickCateContent.id", "`quick_cate_content`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("quickCateContent.createdTime", "`quick_cate_content`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("quickCateContent.updatedTime", "`quick_cate_content`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("quickCateContent.createdBy", "`quick_cate_content`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("quickCateContent.updatedBy", "`quick_cate_content`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("quickCateContent.content", "`quick_cate_content`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("quickCateContent.cateId", "`quick_cate_content`.`cate_id`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("quickCate.id", "`quick_cate`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("quickCate.createdTime", "`quick_cate`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("quickCate.updatedTime", "`quick_cate`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("quickCate.createdBy", "`quick_cate`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("quickCate.updatedBy", "`quick_cate`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("quickCate.cateName", "`quick_cate`.`cate_name`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("quickCate.createUId", "`quick_cate`.`create_u_id`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("id", "`quick_cate_content`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("createdTime", "`quick_cate_content`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("updatedTime", "`quick_cate_content`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("createdBy", "`quick_cate_content`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("updatedBy", "`quick_cate_content`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("content", "`quick_cate_content`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("cateId", "`quick_cate_content`.`cate_id`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("cateName", "`quick_cate`.`cate_name`");
        orderByParamToColumnMap.get("AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A").put("createUId", "`quick_cate`.`create_u_id`");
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
