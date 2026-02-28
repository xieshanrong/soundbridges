package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SelfDirectedPracticeConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_986713B39A4F12E15198385F1E7076A0; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadSelfDirectedPracticeConfigTableView_1CustomizeServiceMapper; 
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
public class LoadSelfDirectedPracticeConfigTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadSelfDirectedPracticeConfigTableView_1CustomizeServiceMapper loadSelfDirectedPracticeConfigTableView_1CustomizeServiceMapper;

    public AnonymousStructure_986713B39A4F12E15198385F1E7076A0 loadSelfDirectedPracticeConfigTableView_1(Long page, Long size, String sort, String order, SelfDirectedPracticeConfigEntity filter) {
        AnonymousStructure_986713B39A4F12E15198385F1E7076A0 result = new AnonymousStructure_986713B39A4F12E15198385F1E7076A0();
        result = Buildins.function().createListPage(loadSelfDirectedPracticeConfigTableView_1CustomizeServiceMapper.getAnonymousStructure_B64BD634914AA4A9A5A1160167087986(filter, page, size, getTableField("AnonymousStructure_B64BD634914AA4A9A5A1160167087986", sort), order), loadSelfDirectedPracticeConfigTableView_1CustomizeServiceMapper.countAnonymousStructure_B64BD634914AA4A9A5A1160167087986(filter, page, size, getTableField("AnonymousStructure_B64BD634914AA4A9A5A1160167087986", sort), order).intValue(), AnonymousStructure_986713B39A4F12E15198385F1E7076A0.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadSelfDirectedPracticeConfigTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_B64BD634914AA4A9A5A1160167087986", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.id", "`self_directed_practice_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.createdTime", "`self_directed_practice_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.updatedTime", "`self_directed_practice_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.createdBy", "`self_directed_practice_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.updatedBy", "`self_directed_practice_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.type", "`self_directed_practice_config`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.name", "`self_directed_practice_config`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.pinyin", "`self_directed_practice_config`.`pinyin`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.feedback", "`self_directed_practice_config`.`feedback`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.picUrl", "`self_directed_practice_config`.`pic_url`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.score", "`self_directed_practice_config`.`score`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.status", "`self_directed_practice_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.phraseType", "`self_directed_practice_config`.`phrase_type`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.sentenceType", "`self_directed_practice_config`.`sentence_type`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.articleType", "`self_directed_practice_config`.`article_type`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.title", "`self_directed_practice_config`.`title`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.content", "`self_directed_practice_config`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("selfDirectedPracticeConfig.poemContentList", "`self_directed_practice_config`.`poem_content_list`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("id", "`self_directed_practice_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("createdTime", "`self_directed_practice_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("updatedTime", "`self_directed_practice_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("createdBy", "`self_directed_practice_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("updatedBy", "`self_directed_practice_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("type", "`self_directed_practice_config`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("name", "`self_directed_practice_config`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("pinyin", "`self_directed_practice_config`.`pinyin`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("feedback", "`self_directed_practice_config`.`feedback`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("picUrl", "`self_directed_practice_config`.`pic_url`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("score", "`self_directed_practice_config`.`score`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("status", "`self_directed_practice_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("phraseType", "`self_directed_practice_config`.`phrase_type`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("sentenceType", "`self_directed_practice_config`.`sentence_type`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("articleType", "`self_directed_practice_config`.`article_type`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("title", "`self_directed_practice_config`.`title`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("content", "`self_directed_practice_config`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_B64BD634914AA4A9A5A1160167087986").put("poemContentList", "`self_directed_practice_config`.`poem_content_list`");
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
