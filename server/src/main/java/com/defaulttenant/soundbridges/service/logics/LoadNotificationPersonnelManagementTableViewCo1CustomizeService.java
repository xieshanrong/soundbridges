package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundNotificationPersonnelListEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_850F3A56D16AD65FADB10FF45A5FC165; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadNotificationPersonnelManagementTableViewCo1CustomizeServiceMapper; 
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
public class LoadNotificationPersonnelManagementTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadNotificationPersonnelManagementTableViewCo1CustomizeServiceMapper loadNotificationPersonnelManagementTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_850F3A56D16AD65FADB10FF45A5FC165 loadNotificationPersonnelManagementTableViewCo1(Long page, Long size, String sort, String order, SoundNotificationPersonnelListEntity filter) {
        AnonymousStructure_850F3A56D16AD65FADB10FF45A5FC165 result = new AnonymousStructure_850F3A56D16AD65FADB10FF45A5FC165();
        result = Buildins.function().createListPage(loadNotificationPersonnelManagementTableViewCo1CustomizeServiceMapper.getAnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862(filter, page, size, getTableField("AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862", sort), order), loadNotificationPersonnelManagementTableViewCo1CustomizeServiceMapper.countAnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862(filter, page, size, getTableField("AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862", sort), order).intValue(), AnonymousStructure_850F3A56D16AD65FADB10FF45A5FC165.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadNotificationPersonnelManagementTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862").put("soundNotificationPersonnelList.id", "`sound_notification_personnel_list`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862").put("soundNotificationPersonnelList.createdTime", "`sound_notification_personnel_list`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862").put("soundNotificationPersonnelList.updatedTime", "`sound_notification_personnel_list`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862").put("soundNotificationPersonnelList.createdBy", "`sound_notification_personnel_list`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862").put("soundNotificationPersonnelList.updatedBy", "`sound_notification_personnel_list`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862").put("soundNotificationPersonnelList.contactNumber", "`sound_notification_personnel_list`.`contact_number`");
        orderByParamToColumnMap.get("AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862").put("id", "`sound_notification_personnel_list`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862").put("createdTime", "`sound_notification_personnel_list`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862").put("updatedTime", "`sound_notification_personnel_list`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862").put("createdBy", "`sound_notification_personnel_list`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862").put("updatedBy", "`sound_notification_personnel_list`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862").put("contactNumber", "`sound_notification_personnel_list`.`contact_number`");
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
