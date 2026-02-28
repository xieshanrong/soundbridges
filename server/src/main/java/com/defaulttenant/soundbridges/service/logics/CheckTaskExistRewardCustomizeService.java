package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ActivityResourceAllocationEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundMaterialConfigEntity; 
import com.defaulttenant.soundbridges.service.entities.ActivityResourceAllocationEntityService; 
import com.defaulttenant.soundbridges.service.entities.SoundMaterialConfigEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.HashMap; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CheckTaskExistRewardCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SoundMaterialConfigEntityService soundMaterialConfigEntityService;

    @Autowired
    private ActivityResourceAllocationEntityService activityResourceAllocationEntityService;

    public Map<String, String> checkTaskExistReward(Long taskId, String materialConfigId, String userId) {
        SoundMaterialConfigEntity soundMaterialConfig = new SoundMaterialConfigEntity();
        ActivityResourceAllocationEntity activityResourceAllocation = new ActivityResourceAllocationEntity();
        Map<String, String> result = new HashMap<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("checkTaskExistReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",taskId:")).append(Buildins.function().toString(taskId)).append(Buildins.function().toString(",userId:")).append(Buildins.function().toString(userId)).append(Buildins.function().toString(",materialConfigId:")).append(Buildins.function().toString(materialConfigId)).toString()));
        if ((Buildins.function().equals(userId, GlobalContext.getSessionVariable().currentUser.userId))) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "用户id错误，异常请求！");
            return result;
        } 

        soundMaterialConfig = soundMaterialConfigEntityService.get(Buildins.function().convert(materialConfigId, Long.class)); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("checkTaskExistReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，SoundMaterialConfig：")).append(Buildins.function().toString(soundMaterialConfig)).toString()));
        if (((Buildins.function().notEquals(soundMaterialConfig, null)) && (Buildins.function().notEquals(soundMaterialConfig.remainingQuantity, null)))) {
        } else {
            Buildins.function().mapPut(result, "code", "-2");
            Buildins.function().mapPut(result, "msg", "当前活动任务查无奖励配置！");
            return result;
        } 

        if ((soundMaterialConfig.remainingQuantity.compareTo(1L) >= 0)) {
        } else {
            Buildins.function().mapPut(result, "code", "-3");
            Buildins.function().mapPut(result, "msg", "当前活动任务奖励已领取完，敬请期待 下次活动！");
            return result;
        } 

        activityResourceAllocation = activityResourceAllocationEntityService.get(soundMaterialConfig.activityResourceAllocationId); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("checkTaskExistReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，ActivityResourceAllocation：")).append(Buildins.function().toString(activityResourceAllocation)).toString()));
        if (Buildins.function().hasValue(activityResourceAllocation)) {
        } else {
            Buildins.function().mapPut(result, "code", "-4");
            Buildins.function().mapPut(result, "msg", "当前活动查无奖励配置！");
            return result;
        } 

        if ((activityResourceAllocation.remainingQuantity.compareTo(1L) >= 0)) {
        } else {
            Buildins.function().mapPut(result, "code", "-5");
            Buildins.function().mapPut(result, "msg", "当前活动奖励已领取完，敬请期待 下次活动！");
            return result;
        } 

        Buildins.function().mapPut(result, "code", "1");
        Buildins.function().mapPut(result, "msg", "当前活动任务奖励充足，请继续参与！");
        return result;
    } 

}
