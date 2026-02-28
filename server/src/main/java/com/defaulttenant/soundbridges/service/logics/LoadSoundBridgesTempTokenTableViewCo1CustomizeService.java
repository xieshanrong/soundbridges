package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_086AE94764125DB1F6045C447752598B; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadSoundBridgesTempTokenTableViewCo1CustomizeServiceMapper; 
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
public class LoadSoundBridgesTempTokenTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadSoundBridgesTempTokenTableViewCo1CustomizeServiceMapper loadSoundBridgesTempTokenTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_086AE94764125DB1F6045C447752598B loadSoundBridgesTempTokenTableViewCo1(Long page, Long size, String sort, String order, SoundBridgesTempTokenEntity filter, ZonedDateTime startTime, ZonedDateTime endTime) {
        AnonymousStructure_086AE94764125DB1F6045C447752598B result = new AnonymousStructure_086AE94764125DB1F6045C447752598B();
        result = Buildins.function().createListPage(loadSoundBridgesTempTokenTableViewCo1CustomizeServiceMapper.getAnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5(filter, page, size, startTime, endTime, getTableField("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5", sort), order), loadSoundBridgesTempTokenTableViewCo1CustomizeServiceMapper.countAnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5(filter, page, size, startTime, endTime, getTableField("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5", sort), order).intValue(), AnonymousStructure_086AE94764125DB1F6045C447752598B.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadSoundBridgesTempTokenTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("soundBridgesTempToken.id", "`sound_bridges_temp_token`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("soundBridgesTempToken.createdTime", "`sound_bridges_temp_token`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("soundBridgesTempToken.updatedTime", "`sound_bridges_temp_token`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("soundBridgesTempToken.createdBy", "`sound_bridges_temp_token`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("soundBridgesTempToken.updatedBy", "`sound_bridges_temp_token`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("soundBridgesTempToken.userId", "`sound_bridges_temp_token`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("soundBridgesTempToken.userName", "`sound_bridges_temp_token`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("soundBridgesTempToken.token", "`sound_bridges_temp_token`.`token`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("soundBridgesTempToken.expTime", "`sound_bridges_temp_token`.`exp_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("soundBridgesTempToken.loginType", "`sound_bridges_temp_token`.`login_type`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("soundBridgesTempToken.loginBrowser", "`sound_bridges_temp_token`.`login_browser`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("soundBridgesTempToken.loginOperatingSystem", "`sound_bridges_temp_token`.`login_operating_system`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("soundBridgesTempToken.loginStaus", "`sound_bridges_temp_token`.`login_staus`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("id", "`sound_bridges_temp_token`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("createdTime", "`sound_bridges_temp_token`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("updatedTime", "`sound_bridges_temp_token`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("createdBy", "`sound_bridges_temp_token`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("updatedBy", "`sound_bridges_temp_token`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("userId", "`sound_bridges_temp_token`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("userName", "`sound_bridges_temp_token`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("token", "`sound_bridges_temp_token`.`token`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("expTime", "`sound_bridges_temp_token`.`exp_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("loginType", "`sound_bridges_temp_token`.`login_type`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("loginBrowser", "`sound_bridges_temp_token`.`login_browser`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("loginOperatingSystem", "`sound_bridges_temp_token`.`login_operating_system`");
        orderByParamToColumnMap.get("AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5").put("loginStaus", "`sound_bridges_temp_token`.`login_staus`");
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
