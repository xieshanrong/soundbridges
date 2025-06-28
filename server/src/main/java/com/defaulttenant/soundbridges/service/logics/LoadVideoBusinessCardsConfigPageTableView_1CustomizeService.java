package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.HashMap; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsConfigEntity; 
import com.defaulttenant.soundbridges.repository.LoadVideoBusinessCardsConfigPageTableView_1CustomizeServiceMapper; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7810753B6C04C51A01BBBA7CCB6D68AE; 
import java.util.Map; 
import org.slf4j.Logger; 
import java.lang.reflect.Field; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LoadVideoBusinessCardsConfigPageTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadVideoBusinessCardsConfigPageTableView_1CustomizeServiceMapper loadVideoBusinessCardsConfigPageTableView_1CustomizeServiceMapper;

    public AnonymousStructure_7810753B6C04C51A01BBBA7CCB6D68AE loadVideoBusinessCardsConfigPageTableView_1(Long page, Long size, String sort, String order, VideoBusinessCardsConfigEntity filter) {
        AnonymousStructure_7810753B6C04C51A01BBBA7CCB6D68AE result = new AnonymousStructure_7810753B6C04C51A01BBBA7CCB6D68AE();
        result = CommonFunctionUtil.createListPage(loadVideoBusinessCardsConfigPageTableView_1CustomizeServiceMapper.getAnonymousStructure_30DC60AF19FD05A52A3719624899EAFE(filter, page, size, getTableField("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE", sort), order), loadVideoBusinessCardsConfigPageTableView_1CustomizeServiceMapper.countAnonymousStructure_30DC60AF19FD05A52A3719624899EAFE(filter, page, size, getTableField("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE", sort), order).intValue(), AnonymousStructure_7810753B6C04C51A01BBBA7CCB6D68AE.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadVideoBusinessCardsConfigPageTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("videoBusinessCardsConfig.id", "`video_business_cards_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("videoBusinessCardsConfig.createdTime", "`video_business_cards_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("videoBusinessCardsConfig.updatedTime", "`video_business_cards_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("videoBusinessCardsConfig.createdBy", "`video_business_cards_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("videoBusinessCardsConfig.updatedBy", "`video_business_cards_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("videoBusinessCardsConfig.templateId", "`video_business_cards_config`.`template_id`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("videoBusinessCardsConfig.templateContent", "`video_business_cards_config`.`template_content`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("videoBusinessCardsConfig.status", "`video_business_cards_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("videoBusinessCardsConfig.templateUrl", "`video_business_cards_config`.`template_url`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("id", "`video_business_cards_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("createdTime", "`video_business_cards_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("updatedTime", "`video_business_cards_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("createdBy", "`video_business_cards_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("updatedBy", "`video_business_cards_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("templateId", "`video_business_cards_config`.`template_id`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("templateContent", "`video_business_cards_config`.`template_content`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("status", "`video_business_cards_config`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE").put("templateUrl", "`video_business_cards_config`.`template_url`");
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
