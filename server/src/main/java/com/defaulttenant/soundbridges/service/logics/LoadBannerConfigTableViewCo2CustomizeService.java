package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.BannerConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1F6DDF4C9FA3345F9F56DD8261263FB2; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadBannerConfigTableViewCo2CustomizeServiceMapper; 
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
public class LoadBannerConfigTableViewCo2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadBannerConfigTableViewCo2CustomizeServiceMapper loadBannerConfigTableViewCo2CustomizeServiceMapper;

    public AnonymousStructure_1F6DDF4C9FA3345F9F56DD8261263FB2 loadBannerConfigTableViewCo2(Long page, Long size, String sort, String order, BannerConfigEntity filter) {
        AnonymousStructure_1F6DDF4C9FA3345F9F56DD8261263FB2 result = new AnonymousStructure_1F6DDF4C9FA3345F9F56DD8261263FB2();
        result = Buildins.function().createListPage(loadBannerConfigTableViewCo2CustomizeServiceMapper.getAnonymousStructure_5297D3E0DEB09EB344F264F952300A85(filter, page, size, getTableField("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85", sort), order), loadBannerConfigTableViewCo2CustomizeServiceMapper.countAnonymousStructure_5297D3E0DEB09EB344F264F952300A85(filter, page, size, getTableField("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85", sort), order).intValue(), AnonymousStructure_1F6DDF4C9FA3345F9F56DD8261263FB2.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadBannerConfigTableViewCo2CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.id", "`banner_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.createdTime", "`banner_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.updatedTime", "`banner_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.createdBy", "`banner_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.updatedBy", "`banner_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.name", "`banner_config`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.imageUrl", "`banner_config`.`image_url`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.jumpPath", "`banner_config`.`jump_path`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.enableRule", "`banner_config`.`enable_rule`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.ruleContent", "`banner_config`.`rule_content`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.enablePromotion", "`banner_config`.`enable_promotion`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.promotionContent", "`banner_config`.`promotion_content`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.isActive", "`banner_config`.`is_active`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.position", "`banner_config`.`position`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.sortOrder", "`banner_config`.`sort_order`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("bannerConfig.enableWhitelist", "`banner_config`.`enable_whitelist`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("id", "`banner_config`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("createdTime", "`banner_config`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("updatedTime", "`banner_config`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("createdBy", "`banner_config`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("updatedBy", "`banner_config`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("name", "`banner_config`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("imageUrl", "`banner_config`.`image_url`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("jumpPath", "`banner_config`.`jump_path`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("enableRule", "`banner_config`.`enable_rule`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("ruleContent", "`banner_config`.`rule_content`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("enablePromotion", "`banner_config`.`enable_promotion`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("promotionContent", "`banner_config`.`promotion_content`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("isActive", "`banner_config`.`is_active`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("position", "`banner_config`.`position`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("sortOrder", "`banner_config`.`sort_order`");
        orderByParamToColumnMap.get("AnonymousStructure_5297D3E0DEB09EB344F264F952300A85").put("enableWhitelist", "`banner_config`.`enable_whitelist`");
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
