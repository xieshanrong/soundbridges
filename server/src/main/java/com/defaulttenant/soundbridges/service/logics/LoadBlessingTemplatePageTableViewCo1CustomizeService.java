package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.BlessingTemplateEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D222889E3F32FC226A8454F89AD2BFF2; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadBlessingTemplatePageTableViewCo1CustomizeServiceMapper; 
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
public class LoadBlessingTemplatePageTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadBlessingTemplatePageTableViewCo1CustomizeServiceMapper loadBlessingTemplatePageTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_D222889E3F32FC226A8454F89AD2BFF2 loadBlessingTemplatePageTableViewCo1(Long page, Long size, String sort, String order, BlessingTemplateEntity filter) {
        AnonymousStructure_D222889E3F32FC226A8454F89AD2BFF2 result = new AnonymousStructure_D222889E3F32FC226A8454F89AD2BFF2();
        result = Buildins.function().createListPage(loadBlessingTemplatePageTableViewCo1CustomizeServiceMapper.getAnonymousStructure_310432043DFE8BC77AECF00797773AB6(filter, page, size, getTableField("AnonymousStructure_310432043DFE8BC77AECF00797773AB6", sort), order), loadBlessingTemplatePageTableViewCo1CustomizeServiceMapper.countAnonymousStructure_310432043DFE8BC77AECF00797773AB6(filter, page, size, getTableField("AnonymousStructure_310432043DFE8BC77AECF00797773AB6", sort), order).intValue(), AnonymousStructure_D222889E3F32FC226A8454F89AD2BFF2.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadBlessingTemplatePageTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_310432043DFE8BC77AECF00797773AB6", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("blessingTemplate.id", "`blessing_template`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("blessingTemplate.createdTime", "`blessing_template`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("blessingTemplate.updatedTime", "`blessing_template`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("blessingTemplate.createdBy", "`blessing_template`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("blessingTemplate.updatedBy", "`blessing_template`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("blessingTemplate.templateName", "`blessing_template`.`template_name`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("blessingTemplate.coverImgUrl", "`blessing_template`.`cover_img_url`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("blessingTemplate.content", "`blessing_template`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("blessingTemplate.isEnabled", "`blessing_template`.`is_enabled`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("blessingTemplate.sort", "`blessing_template`.`sort`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("blessingTemplate.coverImgBgUrl", "`blessing_template`.`cover_img_bg_url`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("blessingTemplate.templateName1", "`blessing_template`.`template_name1`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("blessingTemplate.sortPageImg", "`blessing_template`.`sort_page_img`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("id", "`blessing_template`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("createdTime", "`blessing_template`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("updatedTime", "`blessing_template`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("createdBy", "`blessing_template`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("updatedBy", "`blessing_template`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("templateName", "`blessing_template`.`template_name`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("coverImgUrl", "`blessing_template`.`cover_img_url`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("content", "`blessing_template`.`content`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("isEnabled", "`blessing_template`.`is_enabled`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("sort", "`blessing_template`.`sort`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("coverImgBgUrl", "`blessing_template`.`cover_img_bg_url`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("templateName1", "`blessing_template`.`template_name1`");
        orderByParamToColumnMap.get("AnonymousStructure_310432043DFE8BC77AECF00797773AB6").put("sortPageImg", "`blessing_template`.`sort_page_img`");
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
