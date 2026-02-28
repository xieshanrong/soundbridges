package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesLoginlogEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2ACC97A0504B19B9C5EC7D0C487EDC9B; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LoadUserloginlogTableView_Co_1CustomizeServiceMapper; 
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
public class LoadUserloginlogTableView_Co_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoadUserloginlogTableView_Co_1CustomizeServiceMapper loadUserloginlogTableView_Co_1CustomizeServiceMapper;

    public AnonymousStructure_2ACC97A0504B19B9C5EC7D0C487EDC9B loadUserloginlogTableView_Co_1(Long page, Long size, String sort, String order, SoundBridgesLoginlogEntity filter, ZonedDateTime statime, ZonedDateTime endtime) {
        AnonymousStructure_2ACC97A0504B19B9C5EC7D0C487EDC9B result = new AnonymousStructure_2ACC97A0504B19B9C5EC7D0C487EDC9B();
        if (Buildins.function().hasValue(filter.loginPhone)) {
            filter.loginPhone = aesEncService.aesEnc(filter.loginPhone); 
            result = Buildins.function().createListPage(loadUserloginlogTableView_Co_1CustomizeServiceMapper.getAnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E(filter, statime, page, size, endtime, getTableField("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E", sort), order), loadUserloginlogTableView_Co_1CustomizeServiceMapper.countAnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E(filter, statime, page, size, endtime, getTableField("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E", sort), order).intValue(), AnonymousStructure_2ACC97A0504B19B9C5EC7D0C487EDC9B.class); 
        } else {
            result = Buildins.function().createListPage(loadUserloginlogTableView_Co_1CustomizeServiceMapper.getAnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E1(filter, statime, page, size, endtime, getTableField("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E", sort), order), loadUserloginlogTableView_Co_1CustomizeServiceMapper.countAnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E1(filter, statime, page, size, endtime, getTableField("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E", sort), order).intValue(), AnonymousStructure_2ACC97A0504B19B9C5EC7D0C487EDC9B.class); 
        } 

        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadUserloginlogTableView_Co_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("soundBridgesLoginlog.id", "`sound_bridges_loginlog`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("soundBridgesLoginlog.createdTime", "`sound_bridges_loginlog`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("soundBridgesLoginlog.updatedTime", "`sound_bridges_loginlog`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("soundBridgesLoginlog.createdBy", "`sound_bridges_loginlog`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("soundBridgesLoginlog.updatedBy", "`sound_bridges_loginlog`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("soundBridgesLoginlog.userId", "`sound_bridges_loginlog`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("soundBridgesLoginlog.userName", "`sound_bridges_loginlog`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("soundBridgesLoginlog.displayName", "`sound_bridges_loginlog`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("soundBridgesLoginlog.loginTime", "`sound_bridges_loginlog`.`login_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("soundBridgesLoginlog.loginStatus", "`sound_bridges_loginlog`.`login_status`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("soundBridgesLoginlog.loginPhone", "`sound_bridges_loginlog`.`login_phone`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("id", "`sound_bridges_loginlog`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("createdTime", "`sound_bridges_loginlog`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("updatedTime", "`sound_bridges_loginlog`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("createdBy", "`sound_bridges_loginlog`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("updatedBy", "`sound_bridges_loginlog`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("userId", "`sound_bridges_loginlog`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("userName", "`sound_bridges_loginlog`.`user_name`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("displayName", "`sound_bridges_loginlog`.`display_name`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("loginTime", "`sound_bridges_loginlog`.`login_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("loginStatus", "`sound_bridges_loginlog`.`login_status`");
        orderByParamToColumnMap.get("AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E").put("loginPhone", "`sound_bridges_loginlog`.`login_phone`");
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
