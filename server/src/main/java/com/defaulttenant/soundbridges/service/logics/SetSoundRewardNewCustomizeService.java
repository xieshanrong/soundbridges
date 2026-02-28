package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundMaterialConfigEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundUserSubtaskEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ReceiveStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CACD5355A1D182591C8B4B78879C230; 
import com.defaulttenant.soundbridges.repository.SetSoundRewardNewCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SoundMaterialConfigEntityService; 
import com.defaulttenant.soundbridges.service.entities.SoundRewardEntityService; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class SetSoundRewardNewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SetSoundRewardNewCustomizeServiceMapper setSoundRewardNewCustomizeServiceMapper;

    @Autowired
    private SoundMaterialConfigEntityService soundMaterialConfigEntityService;

    @Autowired
    private SoundRewardEntityService soundRewardEntityService;

    public Map<String, String> setSoundRewardNew(Long taskId, String userId, String materialConfigId) {
        List<AnonymousStructure_6CACD5355A1D182591C8B4B78879C230> UserEnrollmentList = new ArrayList<>();
        List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> SoundUserSubtaskList = new ArrayList<>();
        SoundUserSubtaskEntity SoundUserSubtask = new SoundUserSubtaskEntity();
        SoundMaterialConfigEntity SoundMaterialConfig = new SoundMaterialConfigEntity();
        SoundRewardEntity SoundRewardObj = new SoundRewardEntity();
        SoundRewardEntity SoundReward = new SoundRewardEntity();
        Map<String, String> result = new HashMap<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("奖励金新增数据---userId:")).append(Buildins.function().toString(userId)).append(Buildins.function().toString(",taskId:")).append(Buildins.function().toString(taskId)).append(Buildins.function().toString(",materialConfigId:")).append(Buildins.function().toString(materialConfigId)).toString()));
        UserEnrollmentList = setSoundRewardNewCustomizeServiceMapper.getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(userId); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("奖励金新增数据---userId:")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，UserEnrollmentList：")).append(Buildins.function().toString(JacksonUtils.toJson(UserEnrollmentList))).toString()));
        if (((Buildins.function().notEquals(UserEnrollmentList, null)) && (Buildins.function().length(UserEnrollmentList).compareTo(0L) > 0))) {
        } else {
            Buildins.function().mapPut(result, "code", "-2");
            Buildins.function().mapPut(result, "msg", "用户未报名或报名审核未通过！");
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("奖励金新增数据---userId:")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，最终结果返回：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
            return result;
        } 

        SoundUserSubtaskList = setSoundRewardNewCustomizeServiceMapper.getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(materialConfigId, userId, taskId); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("奖励金新增数据---userId:")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，SoundUserSubtaskList：")).append(Buildins.function().toString(JacksonUtils.toJson(SoundUserSubtaskList))).toString()));
        if (((Buildins.function().notEquals(SoundUserSubtaskList, null)) && (Buildins.function().length(SoundUserSubtaskList).compareTo(0L) > 0))) {
            SoundUserSubtask = Buildins.function().get(SoundUserSubtaskList, 0L).soundUserSubtask; 
        } else {
            Buildins.function().mapPut(result, "code", "-3");
            Buildins.function().mapPut(result, "msg", "查无当前任务或当前任务未完成，无法进行领取奖励！");
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("奖励金新增数据---userId:")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，最终结果返回：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
            return result;
        } 

        SoundRewardObj = setSoundRewardNewCustomizeServiceMapper.getSql1(materialConfigId, userId, taskId); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("奖励金新增数据---userId:")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，SoundRewardObj：")).append(Buildins.function().toString(JacksonUtils.toJson(SoundRewardObj))).toString()));
        if (((Buildins.function().notEquals(null, SoundRewardObj)) && Buildins.function().hasValue(SoundRewardObj))) {
            Buildins.function().mapPut(result, "code", "-7");
            Buildins.function().mapPut(result, "msg", "已存在奖励记录，无法重复生成！");
            return result;
        } else {
        } 

        SoundMaterialConfig = soundMaterialConfigEntityService.get(Buildins.function().convert(materialConfigId, Long.class)); 
        SoundReward.taskId = taskId; 
        SoundReward.receiveStatus = ReceiveStatusEnum.FIELD_0; 
        SoundReward.materialConfigId = materialConfigId; 
        SoundReward.materialId = SoundUserSubtask.materialId; 
        SoundReward.userId = userId; 
        SoundReward.amount = Buildins.function().convert(SoundMaterialConfig.rewardAmount, Long.class); 

        SoundReward = soundRewardEntityService.createOrUpdate(SoundReward, null); 
        Buildins.function().mapPut(result, "code", "1");
        Buildins.function().mapPut(result, "msg", "success");
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("奖励金新增数据---userId:")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，最终结果返回：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
