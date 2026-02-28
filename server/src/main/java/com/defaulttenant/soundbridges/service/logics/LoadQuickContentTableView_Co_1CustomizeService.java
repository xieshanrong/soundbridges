package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.QuickCateContentEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_744A4250662BFD9135B8A2B6CDA6250C; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadQuickContentTableView_Co_1CustomizeServiceMapper; 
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
public class LoadQuickContentTableView_Co_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadQuickContentTableView_Co_1CustomizeServiceMapper loadQuickContentTableView_Co_1CustomizeServiceMapper;

    public AnonymousStructure_744A4250662BFD9135B8A2B6CDA6250C loadQuickContentTableView_Co_1(Long page, Long size, String sort, String order, QuickCateContentEntity filter) {
        AnonymousStructure_744A4250662BFD9135B8A2B6CDA6250C result = new AnonymousStructure_744A4250662BFD9135B8A2B6CDA6250C();
        result = Buildins.function().createListPage(loadQuickContentTableView_Co_1CustomizeServiceMapper.getAnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF(filter, page, size, getTableField("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF", sort), order), loadQuickContentTableView_Co_1CustomizeServiceMapper.countAnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF(filter, page, size, getTableField("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF", sort), order).intValue(), AnonymousStructure_744A4250662BFD9135B8A2B6CDA6250C.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadQuickContentTableView_Co_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF").put("quickCateContent.id", "`quick_cate_content`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF").put("quickCateContent.createdTime", "`quick_cate_content`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF").put("quickCateContent.updatedTime", "`quick_cate_content`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF").put("quickCateContent.createdBy", "`quick_cate_content`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF").put("quickCateContent.updatedBy", "`quick_cate_content`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF").put("quickCateContent.content", "`quick_cate_content`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF").put("quickCateContent.cateId", "`quick_cate_content`.`cate_id`");
        orderByParamToColumnMap.get("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF").put("id", "`quick_cate_content`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF").put("createdTime", "`quick_cate_content`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF").put("updatedTime", "`quick_cate_content`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF").put("createdBy", "`quick_cate_content`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF").put("updatedBy", "`quick_cate_content`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF").put("content", "`quick_cate_content`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF").put("cateId", "`quick_cate_content`.`cate_id`");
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
