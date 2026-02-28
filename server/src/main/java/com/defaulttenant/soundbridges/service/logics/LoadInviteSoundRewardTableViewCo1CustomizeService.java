package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.InviteSoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_46FE8A6515A6F181964FE89A96C60580; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadInviteSoundRewardTableViewCo1CustomizeServiceMapper; 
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
public class LoadInviteSoundRewardTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadInviteSoundRewardTableViewCo1CustomizeServiceMapper loadInviteSoundRewardTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_46FE8A6515A6F181964FE89A96C60580 loadInviteSoundRewardTableViewCo1(Long page, Long size, String sort, String order, InviteSoundRewardEntity filter) {
        AnonymousStructure_46FE8A6515A6F181964FE89A96C60580 result = new AnonymousStructure_46FE8A6515A6F181964FE89A96C60580();
        result = Buildins.function().createListPage(loadInviteSoundRewardTableViewCo1CustomizeServiceMapper.getAnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9(filter, page, size, getTableField("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9", sort), order), loadInviteSoundRewardTableViewCo1CustomizeServiceMapper.countAnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9(filter, page, size, getTableField("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9", sort), order).intValue(), AnonymousStructure_46FE8A6515A6F181964FE89A96C60580.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadInviteSoundRewardTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("inviteSoundReward.id", "`invite_sound_reward`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("inviteSoundReward.createdTime", "`invite_sound_reward`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("inviteSoundReward.updatedTime", "`invite_sound_reward`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("inviteSoundReward.createdBy", "`invite_sound_reward`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("inviteSoundReward.updatedBy", "`invite_sound_reward`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("inviteSoundReward.userId", "`invite_sound_reward`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("inviteSoundReward.taskId", "`invite_sound_reward`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("inviteSoundReward.receiveStatus", "`invite_sound_reward`.`receive_status`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("inviteSoundReward.rewardTime", "`invite_sound_reward`.`reward_time`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("inviteSoundReward.expireTime", "`invite_sound_reward`.`expire_time`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("inviteSoundReward.amount", "`invite_sound_reward`.`amount`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("inviteSoundReward.materialConfigId", "`invite_sound_reward`.`material_config_id`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("inviteSoundReward.irId", "`invite_sound_reward`.`ir_id`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("inviteSoundReward.raTaskId", "`invite_sound_reward`.`ra_task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("inviteSoundReward.raMaterialConfigId", "`invite_sound_reward`.`ra_material_config_id`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("id", "`invite_sound_reward`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("createdTime", "`invite_sound_reward`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("updatedTime", "`invite_sound_reward`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("createdBy", "`invite_sound_reward`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("updatedBy", "`invite_sound_reward`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("userId", "`invite_sound_reward`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("taskId", "`invite_sound_reward`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("receiveStatus", "`invite_sound_reward`.`receive_status`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("rewardTime", "`invite_sound_reward`.`reward_time`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("expireTime", "`invite_sound_reward`.`expire_time`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("amount", "`invite_sound_reward`.`amount`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("materialConfigId", "`invite_sound_reward`.`material_config_id`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("irId", "`invite_sound_reward`.`ir_id`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("raTaskId", "`invite_sound_reward`.`ra_task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9").put("raMaterialConfigId", "`invite_sound_reward`.`ra_material_config_id`");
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
