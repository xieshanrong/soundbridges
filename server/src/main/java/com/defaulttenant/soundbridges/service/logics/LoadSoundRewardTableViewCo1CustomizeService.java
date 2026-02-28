package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_91BC3F7D09FFFE3DCC3A2B3C8AF673BB; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadSoundRewardTableViewCo1CustomizeServiceMapper; 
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
public class LoadSoundRewardTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadSoundRewardTableViewCo1CustomizeServiceMapper loadSoundRewardTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_91BC3F7D09FFFE3DCC3A2B3C8AF673BB loadSoundRewardTableViewCo1(Long page, Long size, String sort, String order, SoundRewardEntity filter, ZonedDateTime StartTime, ZonedDateTime EndTime) {
        AnonymousStructure_91BC3F7D09FFFE3DCC3A2B3C8AF673BB result = new AnonymousStructure_91BC3F7D09FFFE3DCC3A2B3C8AF673BB();
        result = Buildins.function().createListPage(loadSoundRewardTableViewCo1CustomizeServiceMapper.getAnonymousStructure_E92A14D0F246450D62B05758F4982B75(filter, EndTime, page, size, StartTime, getTableField("AnonymousStructure_E92A14D0F246450D62B05758F4982B75", sort), order), loadSoundRewardTableViewCo1CustomizeServiceMapper.countAnonymousStructure_E92A14D0F246450D62B05758F4982B75(filter, EndTime, page, size, StartTime, getTableField("AnonymousStructure_E92A14D0F246450D62B05758F4982B75", sort), order).intValue(), AnonymousStructure_91BC3F7D09FFFE3DCC3A2B3C8AF673BB.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadSoundRewardTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_E92A14D0F246450D62B05758F4982B75", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("soundReward.id", "`sound_reward`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("soundReward.createdTime", "`sound_reward`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("soundReward.updatedTime", "`sound_reward`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("soundReward.createdBy", "`sound_reward`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("soundReward.updatedBy", "`sound_reward`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("soundReward.userId", "`sound_reward`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("soundReward.taskId", "`sound_reward`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("soundReward.receiveStatus", "`sound_reward`.`receive_status`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("soundReward.rewardTime", "`sound_reward`.`reward_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("soundReward.expireTime", "`sound_reward`.`expire_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("soundReward.amount", "`sound_reward`.`amount`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("soundReward.materialConfigId", "`sound_reward`.`material_config_id`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("soundReward.materialId", "`sound_reward`.`material_id`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("id", "`sound_reward`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("createdTime", "`sound_reward`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("updatedTime", "`sound_reward`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("createdBy", "`sound_reward`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("updatedBy", "`sound_reward`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("userId", "`sound_reward`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("taskId", "`sound_reward`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("receiveStatus", "`sound_reward`.`receive_status`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("rewardTime", "`sound_reward`.`reward_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("expireTime", "`sound_reward`.`expire_time`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("amount", "`sound_reward`.`amount`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("materialConfigId", "`sound_reward`.`material_config_id`");
        orderByParamToColumnMap.get("AnonymousStructure_E92A14D0F246450D62B05758F4982B75").put("materialId", "`sound_reward`.`material_id`");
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
