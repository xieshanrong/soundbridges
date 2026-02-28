package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CollectionProgressEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1F7788C610750C29AB573B4B3FBBD0D4; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadCollectionProgressTableViewCo1CustomizeServiceMapper; 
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
public class LoadCollectionProgressTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadCollectionProgressTableViewCo1CustomizeServiceMapper loadCollectionProgressTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_1F7788C610750C29AB573B4B3FBBD0D4 loadCollectionProgressTableViewCo1(Long page, Long size, String sort, String order, CollectionProgressEntity filter) {
        AnonymousStructure_1F7788C610750C29AB573B4B3FBBD0D4 result = new AnonymousStructure_1F7788C610750C29AB573B4B3FBBD0D4();
        result = Buildins.function().createListPage(loadCollectionProgressTableViewCo1CustomizeServiceMapper.getAnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE(filter, page, size, getTableField("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE", sort), order), loadCollectionProgressTableViewCo1CustomizeServiceMapper.countAnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE(filter, page, size, getTableField("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE", sort), order).intValue(), AnonymousStructure_1F7788C610750C29AB573B4B3FBBD0D4.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadCollectionProgressTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("collectionProgress.id", "`collection_progress`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("collectionProgress.createdTime", "`collection_progress`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("collectionProgress.updatedTime", "`collection_progress`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("collectionProgress.createdBy", "`collection_progress`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("collectionProgress.updatedBy", "`collection_progress`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("collectionProgress.userid", "`collection_progress`.`userid`");
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("collectionProgress.curProgress", "`collection_progress`.`cur_progress`");
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("collectionProgress.status", "`collection_progress`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("id", "`collection_progress`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("createdTime", "`collection_progress`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("updatedTime", "`collection_progress`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("createdBy", "`collection_progress`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("updatedBy", "`collection_progress`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("userid", "`collection_progress`.`userid`");
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("curProgress", "`collection_progress`.`cur_progress`");
        orderByParamToColumnMap.get("AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE").put("status", "`collection_progress`.`status`");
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
