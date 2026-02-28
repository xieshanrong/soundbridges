package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.NovelChaptersEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E296D143EE7A388DEB8B1A6E9889EEA8; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadNovelChaptersMgtTableView_jC_2CustomizeServiceMapper; 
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
public class LoadNovelChaptersMgtTableView_jC_2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadNovelChaptersMgtTableView_jC_2CustomizeServiceMapper loadNovelChaptersMgtTableView_jC_2CustomizeServiceMapper;

    public AnonymousStructure_E296D143EE7A388DEB8B1A6E9889EEA8 loadNovelChaptersMgtTableView_jC_2(Long page, Long size, String sort, String order, NovelChaptersEntity filter) {
        AnonymousStructure_E296D143EE7A388DEB8B1A6E9889EEA8 result = new AnonymousStructure_E296D143EE7A388DEB8B1A6E9889EEA8();
        result = Buildins.function().createListPage(loadNovelChaptersMgtTableView_jC_2CustomizeServiceMapper.getAnonymousStructure_649E948143876FEB26A5B8037A29C7CB(filter, page, size, getTableField("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB", sort), order), loadNovelChaptersMgtTableView_jC_2CustomizeServiceMapper.countAnonymousStructure_649E948143876FEB26A5B8037A29C7CB(filter, page, size, getTableField("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB", sort), order).intValue(), AnonymousStructure_E296D143EE7A388DEB8B1A6E9889EEA8.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadNovelChaptersMgtTableView_jC_2CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("novelChapters.id", "`novel_chapters`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("novelChapters.createdTime", "`novel_chapters`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("novelChapters.updatedTime", "`novel_chapters`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("novelChapters.createdBy", "`novel_chapters`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("novelChapters.updatedBy", "`novel_chapters`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("novelChapters.chapterName", "`novel_chapters`.`chapter_name`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("novelChapters.chapterSeveral", "`novel_chapters`.`chapter_several`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("novelChapters.sort", "`novel_chapters`.`sort`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("novelChapters.chapterId", "`novel_chapters`.`chapter_id`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("id", "`novel_chapters`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("createdTime", "`novel_chapters`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("updatedTime", "`novel_chapters`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("createdBy", "`novel_chapters`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("updatedBy", "`novel_chapters`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("chapterName", "`novel_chapters`.`chapter_name`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("chapterSeveral", "`novel_chapters`.`chapter_several`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("sort", "`novel_chapters`.`sort`");
        orderByParamToColumnMap.get("AnonymousStructure_649E948143876FEB26A5B8037A29C7CB").put("chapterId", "`novel_chapters`.`chapter_id`");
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
