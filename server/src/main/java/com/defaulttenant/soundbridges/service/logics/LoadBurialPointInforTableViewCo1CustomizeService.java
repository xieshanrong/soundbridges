package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.BurialPointInforEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_08076F67CCC78C5D20BD57F3CD23A19E; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadBurialPointInforTableViewCo1CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.lang.reflect.Field; 
import java.time.ZonedDateTime; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadBurialPointInforTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadBurialPointInforTableViewCo1CustomizeServiceMapper loadBurialPointInforTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_08076F67CCC78C5D20BD57F3CD23A19E loadBurialPointInforTableViewCo1(Long page, Long size, String sort, String order, BurialPointInforEntity filter, ZonedDateTime endTime, ZonedDateTime startTime) {
        AnonymousStructure_08076F67CCC78C5D20BD57F3CD23A19E result = new AnonymousStructure_08076F67CCC78C5D20BD57F3CD23A19E();
        result = Buildins.function().createListPage(loadBurialPointInforTableViewCo1CustomizeServiceMapper.getAnonymousStructure_671418A7006112B0C46D670B76F7DF4B(filter, page, size, startTime, endTime, getTableField("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B", sort), order), loadBurialPointInforTableViewCo1CustomizeServiceMapper.countAnonymousStructure_671418A7006112B0C46D670B76F7DF4B(filter, page, size, startTime, endTime, getTableField("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B", sort), order).intValue(), AnonymousStructure_08076F67CCC78C5D20BD57F3CD23A19E.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadBurialPointInforTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("burialPointInfor.id", "`burial_point_infor`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("burialPointInfor.createdTime", "`burial_point_infor`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("burialPointInfor.updatedTime", "`burial_point_infor`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("burialPointInfor.createdBy", "`burial_point_infor`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("burialPointInfor.updatedBy", "`burial_point_infor`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("burialPointInfor.userId", "`burial_point_infor`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("burialPointInfor.poinType", "`burial_point_infor`.`poin_type`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("burialPointInfor.recordContent", "`burial_point_infor`.`record_content`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("burialPointInfor.remarks1", "`burial_point_infor`.`remarks1`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("burialPointInfor.remarks2", "`burial_point_infor`.`remarks2`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("burialPointInfor.remarks3", "`burial_point_infor`.`remarks3`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("id", "`burial_point_infor`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("createdTime", "`burial_point_infor`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("updatedTime", "`burial_point_infor`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("createdBy", "`burial_point_infor`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("updatedBy", "`burial_point_infor`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("userId", "`burial_point_infor`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("poinType", "`burial_point_infor`.`poin_type`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("recordContent", "`burial_point_infor`.`record_content`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("remarks1", "`burial_point_infor`.`remarks1`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("remarks2", "`burial_point_infor`.`remarks2`");
        orderByParamToColumnMap.get("AnonymousStructure_671418A7006112B0C46D670B76F7DF4B").put("remarks3", "`burial_point_infor`.`remarks3`");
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
