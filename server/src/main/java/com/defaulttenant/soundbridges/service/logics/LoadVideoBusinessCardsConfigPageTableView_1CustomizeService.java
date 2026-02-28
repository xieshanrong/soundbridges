package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5139733EDD6964118FBB58729B37C493; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadVideoBusinessCardsConfigPageTableView_1CustomizeServiceMapper; 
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
public class LoadVideoBusinessCardsConfigPageTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadVideoBusinessCardsConfigPageTableView_1CustomizeServiceMapper loadVideoBusinessCardsConfigPageTableView_1CustomizeServiceMapper;

    public AnonymousStructure_5139733EDD6964118FBB58729B37C493 loadVideoBusinessCardsConfigPageTableView_1(Long page, Long size, String sort, String order, VideoBusinessCardsConfigEntity filter) {
        AnonymousStructure_5139733EDD6964118FBB58729B37C493 result = new AnonymousStructure_5139733EDD6964118FBB58729B37C493();
        result = Buildins.function().createListPage(loadVideoBusinessCardsConfigPageTableView_1CustomizeServiceMapper.getAnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E(filter, page, size, getTableField("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E", sort), order), loadVideoBusinessCardsConfigPageTableView_1CustomizeServiceMapper.countAnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E(filter, page, size, getTableField("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E", sort), order).intValue(), AnonymousStructure_5139733EDD6964118FBB58729B37C493.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadVideoBusinessCardsConfigPageTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("videoBusinessCardsConfig.id", "`video_business_cards_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("videoBusinessCardsConfig.createdTime", "`video_business_cards_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("videoBusinessCardsConfig.updatedTime", "`video_business_cards_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("videoBusinessCardsConfig.createdBy", "`video_business_cards_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("videoBusinessCardsConfig.updatedBy", "`video_business_cards_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("videoBusinessCardsConfig.templateId", "`video_business_cards_config`.`template_id`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("videoBusinessCardsConfig.templateContent", "`video_business_cards_config`.`template_content`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("videoBusinessCardsConfig.status", "`video_business_cards_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("videoBusinessCardsConfig.templateUrl", "`video_business_cards_config`.`template_url`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("videoBusinessCardsConfig.preTemplateUrl", "`video_business_cards_config`.`pre_template_url`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("id", "`video_business_cards_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("createdTime", "`video_business_cards_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("updatedTime", "`video_business_cards_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("createdBy", "`video_business_cards_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("updatedBy", "`video_business_cards_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("templateId", "`video_business_cards_config`.`template_id`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("templateContent", "`video_business_cards_config`.`template_content`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("status", "`video_business_cards_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("templateUrl", "`video_business_cards_config`.`template_url`");
        orderByParamToColumnMap.get("AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E").put("preTemplateUrl", "`video_business_cards_config`.`pre_template_url`");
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
