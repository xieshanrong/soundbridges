package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.NovelContentEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2F726B84E9965E9AEB1BF4A5F760AB82; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadNovelContentMgtTableView_jC_2CustomizeServiceMapper; 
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
public class LoadNovelContentMgtTableView_jC_2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadNovelContentMgtTableView_jC_2CustomizeServiceMapper loadNovelContentMgtTableView_jC_2CustomizeServiceMapper;

    public AnonymousStructure_2F726B84E9965E9AEB1BF4A5F760AB82 loadNovelContentMgtTableView_jC_2(Long page, Long size, String sort, String order, NovelContentEntity filter) {
        AnonymousStructure_2F726B84E9965E9AEB1BF4A5F760AB82 result = new AnonymousStructure_2F726B84E9965E9AEB1BF4A5F760AB82();
        result = Buildins.function().createListPage(loadNovelContentMgtTableView_jC_2CustomizeServiceMapper.getAnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3(filter, page, size, getTableField("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3", sort), order), loadNovelContentMgtTableView_jC_2CustomizeServiceMapper.countAnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3(filter, page, size, getTableField("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3", sort), order).intValue(), AnonymousStructure_2F726B84E9965E9AEB1BF4A5F760AB82.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadNovelContentMgtTableView_jC_2CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("novelContent.id", "`novel_content`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("novelContent.createdTime", "`novel_content`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("novelContent.updatedTime", "`novel_content`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("novelContent.createdBy", "`novel_content`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("novelContent.updatedBy", "`novel_content`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("novelContent.content", "`novel_content`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("novelContent.contentRole", "`novel_content`.`content_role`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("novelContent.roleName", "`novel_content`.`role_name`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("novelContent.isRead", "`novel_content`.`is_read`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("novelContent.sort", "`novel_content`.`sort`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("novelContent.chapterId", "`novel_content`.`chapter_id`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("novelContent.pinyin", "`novel_content`.`pinyin`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("id", "`novel_content`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("createdTime", "`novel_content`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("updatedTime", "`novel_content`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("createdBy", "`novel_content`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("updatedBy", "`novel_content`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("content", "`novel_content`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("contentRole", "`novel_content`.`content_role`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("roleName", "`novel_content`.`role_name`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("isRead", "`novel_content`.`is_read`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("sort", "`novel_content`.`sort`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("chapterId", "`novel_content`.`chapter_id`");
        orderByParamToColumnMap.get("AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3").put("pinyin", "`novel_content`.`pinyin`");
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
