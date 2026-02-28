package com.defaulttenant.soundbridges.service.logics; 

import com.cmnet.component.redis.tool.api.DistributedLockUtil; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.InviteSoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.entities.InviterRecordEntity; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.entities.SoundMaterialConfigEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundUserSubtaskEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ReceiveStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1CF90B5292ECACBD3E211125270CB111; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_77756B24823D9EAB5A138D7A5E63F973; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE; 
import com.defaulttenant.soundbridges.javalogic.GetTimeStampService; 
import com.defaulttenant.soundbridges.repository.SetSoundRewardCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.InviteSoundRewardEntityService; 
import com.defaulttenant.soundbridges.service.entities.InviterRecordEntityService; 
import com.defaulttenant.soundbridges.service.entities.SoundMaterialConfigEntityService; 
import com.defaulttenant.soundbridges.service.entities.SoundRewardEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class SetSoundRewardCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SetSoundRewardCustomizeServiceMapper setSoundRewardCustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private DistributedLockUtil distributedLockUtil;

    @Autowired
    private GetTimeStampService getTimeStampService;

    @Autowired
    private GetDictIntegerValueCustomizeService getDictIntegerValueCustomizeService;

    @Autowired
    private SoundMaterialConfigEntityService soundMaterialConfigEntityService;

    @Autowired
    private SoundRewardEntityService soundRewardEntityService;

    @Autowired
    private InviterRecordEntityService inviterRecordEntityService;

    @Autowired
    private InviteSoundRewardEntityService inviteSoundRewardEntityService;

    public Map<String, String> setSoundReward(Long taskId, String userId, String materialConfigId) {
        List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> SoundUserSubtaskList = new ArrayList<>();
        SoundUserSubtaskEntity SoundUserSubtask = new SoundUserSubtaskEntity();
        SoundMaterialConfigEntity SoundMaterialConfig = new SoundMaterialConfigEntity();
        SoundRewardEntity SoundRewardObj = new SoundRewardEntity();
        SoundRewardEntity SoundReward = new SoundRewardEntity();
        List<AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3> InviterRecordList = new ArrayList<>();
        InviterRecordEntity InviterRecord = new InviterRecordEntity();
        InviteSoundRewardEntity InviteSoundReward = new InviteSoundRewardEntity();
        String raMaterialConfigId = "";
        SoundMaterialConfigEntity SoundMaterialConfigNew = new SoundMaterialConfigEntity();
        Long InviterRecordLimit = 0L;
        Long limitNum = 0L;
        Long generationCount = 0L;
        String lockKey = "";
        String waitTime = "";
        String leaseTime = "";
        String unit = "";
        Boolean lock = false;
        String starttime = "";
        String endtime = "";
        Long id = 0L;
        LCAPUser LCAPUser = new LCAPUser();
        List<AnonymousStructure_1CF90B5292ECACBD3E211125270CB111> verifyLogoutInfor = new ArrayList<>();
        List<AnonymousStructure_77756B24823D9EAB5A138D7A5E63F973> recruitmentVerifyLogoutInfor = new ArrayList<>();
        List<AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE> materialRecordFrequencyList = new ArrayList<>();
        Long categoryId = 0L;
        Long qualifiedNum = 0L;
        Map<String, String> result = new HashMap<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",taskId:")).append(Buildins.function().toString(taskId)).append(Buildins.function().toString(",userId:")).append(Buildins.function().toString(userId)).append(Buildins.function().toString(",materialConfigId:")).append(Buildins.function().toString(materialConfigId)).toString()));
        if ((Buildins.function().equals(userId, GlobalContext.getSessionVariable().currentUser.userId))) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "用户id错误，异常请求！");
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
            return result;
        } 

        LCAPUser = setSoundRewardCustomizeServiceMapper.getSql1(userId); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",taskId:")).append(Buildins.function().toString(taskId)).append(Buildins.function().toString(",Id:")).append(Buildins.function().toString(LCAPUser.id)).toString()));
        if (Buildins.function().hasValue(LCAPUser)) {
            id = LCAPUser.id; 
        } else {
            id = Buildins.function().convert(materialConfigId, Long.class); 
            if (Buildins.function().hasValue(id)) {
            } else {
                id = Buildins.function().convert(taskId, Long.class); 
            } 

        } 

        lockKey = naslConfigurationComponent.getCustomConfig("distributedLock_activity"); 
        waitTime = naslConfigurationComponent.getCustomConfig("distributedLock_waitTime"); 
        leaseTime = naslConfigurationComponent.getCustomConfig("distributedLock_leaseTime"); 
        unit = naslConfigurationComponent.getCustomConfig("distributedLock_unit"); 
        lock = distributedLockUtil.tryLockWithWait(Buildins.function().convert(id, Long.class), lockKey, Buildins.function().convert(waitTime, Long.class), Buildins.function().convert(leaseTime, Long.class), unit); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userid:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",lockKey:")).append(Buildins.function().toString(lockKey)).append(Buildins.function().toString(",lock:")).append(Buildins.function().toString(lock)).append(Buildins.function().toString(",id:")).append(Buildins.function().toString(id)).toString()));
{
            Boolean _it0 = lock;
            if (Buildins.function().equals(_it0, true)) {
                starttime = getTimeStampService.getTimeStamp(); 
                SoundUserSubtaskList = setSoundRewardCustomizeServiceMapper.getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(materialConfigId, GlobalContext.getSessionVariable().currentUser, taskId); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，SoundUserSubtaskList：")).append(Buildins.function().toString(SoundUserSubtaskList)).toString()));
                if (((Buildins.function().notEquals(SoundUserSubtaskList, null)) && (Buildins.function().length(SoundUserSubtaskList).compareTo(0L) > 0))) {
                    SoundUserSubtask = Buildins.function().get(SoundUserSubtaskList, 0L).soundUserSubtask; 
                } else {
                    Buildins.function().mapPut(result, "code", "-3");
                    Buildins.function().mapPut(result, "msg", "查无当前任务或当前任务未完成，无法进行领取奖励！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(id, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } 

                if (Buildins.function().hasValue(SoundUserSubtask.materialId)) {
                    categoryId = Buildins.function().convert(SoundUserSubtask.materialId, Long.class); 
                    materialRecordFrequencyList = setSoundRewardCustomizeServiceMapper.getAnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE(GlobalContext.getSessionVariable().currentUser, categoryId); 
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，materialRecordFrequencyList：")).append(Buildins.function().toString(Buildins.function().length(materialRecordFrequencyList))).toString()));
                    qualifiedNum = getDictIntegerValueCustomizeService.getDictIntegerValue(SoundUserSubtask.materialConfigId, "rereadQualified", 0L); 
                    if ((Buildins.function().hasValue(materialRecordFrequencyList) && (Buildins.function().length(materialRecordFrequencyList).compareTo(qualifiedNum) >= 0))) {
                        Buildins.function().mapPut(result, "code", "-7");
                        Buildins.function().mapPut(result, "msg", "当前任务存在需要重读内容，重读数不合格，请重读！");
                        distributedLockUtil.releaseLock(Buildins.function().convert(id, Long.class), lockKey);
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                        return result;
                    } else {
                    } 

                } else {
                } 

                SoundRewardObj = setSoundRewardCustomizeServiceMapper.getSql2(GlobalContext.getSessionVariable().currentUser, materialConfigId, taskId); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，SoundRewardObj：")).append(Buildins.function().toString(SoundRewardObj)).toString()));
                if (((Buildins.function().notEquals(null, SoundRewardObj)) && Buildins.function().hasValue(SoundRewardObj))) {
                    Buildins.function().mapPut(result, "code", "-4");
                    Buildins.function().mapPut(result, "msg", "已存在奖励记录，无法重复生成！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(id, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } else {
                } 

                verifyLogoutInfor = setSoundRewardCustomizeServiceMapper.getAnonymousStructure_1CF90B5292ECACBD3E211125270CB111(LCAPUser, materialConfigId, taskId); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",verifyLogoutInfor:")).append(Buildins.function().toString(verifyLogoutInfor)).toString()));
                if ((Buildins.function().hasValue(verifyLogoutInfor) && (Buildins.function().length(verifyLogoutInfor).compareTo(1L) >= 0))) {
                    Buildins.function().mapPut(result, "code", "-5");
                    Buildins.function().mapPut(result, "msg", "检测到您的手机号（或认证的证件号）曾经注销，活动规定一个手机号或一个证件号只能参与一次，奖励记录下发失败!");
                    distributedLockUtil.releaseLock(Buildins.function().convert(id, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } else {
                } 

                SoundMaterialConfig = soundMaterialConfigEntityService.get(Buildins.function().convert(materialConfigId, Long.class)); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，SoundMaterialConfig:")).append(Buildins.function().toString(SoundMaterialConfig)).toString()));
                generationCount = SoundMaterialConfig.claimTimes; 
                while ((generationCount.compareTo(1L) >= 0)) {
                    generationCount = (generationCount - 1L); 
                    SoundReward = Buildins.function().newWithInitiation(new SoundRewardEntity(), _bean1 -> {}); 
                    SoundReward.userId = GlobalContext.getSessionVariable().currentUser.userId; 
                    SoundReward.taskId = taskId; 
                    SoundReward.receiveStatus = ReceiveStatusEnum.FIELD_0; 
                    SoundReward.materialConfigId = materialConfigId; 
                    SoundReward.materialId = SoundUserSubtask.materialId; 
                    SoundReward.amount = Buildins.function().convert(SoundMaterialConfig.rewardAmount, Long.class); 

                    SoundReward = soundRewardEntityService.createOrUpdate(Buildins.function().clone(SoundReward), null); 
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，1-SoundReward:")).append(Buildins.function().toString(SoundReward)).toString()));
                } 

                InviterRecordList = setSoundRewardCustomizeServiceMapper.getAnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3(userId); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",InviterRecordList：")).append(Buildins.function().toString(InviterRecordList)).toString()));
                if ((Buildins.function().hasValue(InviterRecordList) && (Buildins.function().equals(Buildins.function().length(InviterRecordList), 1L)))) {
                    InviterRecord = Buildins.function().get(InviterRecordList, 0L).inviterRecord; 
                    limitNum = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("RecruitmentActivityLimit"), Long.class); 
                    recruitmentVerifyLogoutInfor = setSoundRewardCustomizeServiceMapper.getAnonymousStructure_77756B24823D9EAB5A138D7A5E63F973(InviterRecord); 
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",recruitmentVerifyLogoutInfor：")).append(Buildins.function().toString(recruitmentVerifyLogoutInfor)).append(Buildins.function().toString(",limitNum:")).append(Buildins.function().toString(limitNum)).toString()));
                    if ((Buildins.function().length(recruitmentVerifyLogoutInfor).compareTo(limitNum) >= 0)) {
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",邀请人关联领取奖励超出上限制，recruitmentVerifyLogoutInfor：")).append(Buildins.function().toString(Buildins.function().length(recruitmentVerifyLogoutInfor))).append(Buildins.function().toString(",limitNum:")).append(Buildins.function().toString(limitNum)).toString()));
                    } else {
                        InviterRecordLimit = setSoundRewardCustomizeServiceMapper.getSql3(InviterRecord); 
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",InviterRecord：")).append(Buildins.function().toString(InviterRecord)).append(Buildins.function().toString(",InviterRecordLimit:")).append(Buildins.function().toString(InviterRecordLimit)).append(Buildins.function().toString(",limitNum:")).append(Buildins.function().toString(limitNum)).toString()));
                        if ((Buildins.function().equals(materialConfigId, InviterRecord.phaseOneId))) {
                            InviterRecord.phaseOneResults = true; 
                            if ((InviterRecordLimit.compareTo(limitNum) < 0)) {
                                InviterRecord.isUpperLimit = false; 
                            } else {
                                InviterRecord.isUpperLimit = true; 
                            } 

                            inviterRecordEntityService.update(InviterRecord, Arrays.asList("id", "phaseOneResults", "isUpperLimit"));
                        } else if ((Buildins.function().equals(materialConfigId, InviterRecord.phaseTwoId))) {
                            InviterRecord.phaseTwoResults = true; 
                            if ((InviterRecordLimit.compareTo(limitNum) < 0)) {
                                InviterRecord.isUpperLimit = false; 
                            } else {
                                InviterRecord.isUpperLimit = true; 
                            } 

                            inviterRecordEntityService.update(InviterRecord, Arrays.asList("id", "phaseTwoResults", "isUpperLimit"));
                        } else if ((Buildins.function().equals(materialConfigId, InviterRecord.phaseThreeId))) {
                            InviterRecord.phaseThreeResults = true; 
                            if ((InviterRecordLimit.compareTo(limitNum) < 0)) {
                                InviterRecord.isUpperLimit = false; 
                            } else {
                                InviterRecord.isUpperLimit = true; 
                            } 

                            inviterRecordEntityService.update(InviterRecord, Arrays.asList("id", "phaseThreeResults", "isUpperLimit"));
                        } else if ((Buildins.function().equals(taskId, InviterRecord.phaseTaskId))) {
                            InviterRecord.phaseFourResults = true; 
                            if ((InviterRecordLimit.compareTo(limitNum) < 0)) {
                                InviterRecord.isUpperLimit = false; 
                            } else {
                                InviterRecord.isUpperLimit = true; 
                            } 

                            inviterRecordEntityService.update(InviterRecord, Arrays.asList("id", "phaseFourResults", "isUpperLimit"));
                            if ((InviterRecordLimit.compareTo(limitNum) < 0)) {
                                raMaterialConfigId = naslConfigurationComponent.getCustomConfig("RecruitmentActivityFourId"); 
                                SoundMaterialConfigNew = soundMaterialConfigEntityService.get(Buildins.function().convert(raMaterialConfigId, Long.class)); 
                                InviteSoundReward.receiveStatus = ReceiveStatusEnum.FIELD_0; 
                                InviteSoundReward.raTaskId = new StringBuilder().append(Buildins.function().toString(SoundMaterialConfigNew.taskId)).toString(); 
                                InviteSoundReward.raMaterialConfigId = raMaterialConfigId; 
                                InviteSoundReward.irId = InviterRecord.id; 
                                InviteSoundReward.taskId = InviterRecord.phaseTaskId; 
                                InviteSoundReward.userId = InviterRecord.inviterUserId; 
                                InviteSoundReward.amount = Buildins.function().convert(SoundMaterialConfigNew.rewardAmount, Long.class); 

                                inviteSoundRewardEntityService.create(InviteSoundReward);
                            } else {
                            } 

                        } 

                    } 

                } else {
                } 

                endtime = getTimeStampService.getTimeStamp(); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("setSoundReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).append(Buildins.function().toString("，starttime:")).append(Buildins.function().toString(starttime)).append(Buildins.function().toString(",endtime:")).append(Buildins.function().toString(endtime)).toString()));
                distributedLockUtil.releaseLock(Buildins.function().convert(id, Long.class), lockKey);
                Buildins.function().mapPut(result, "code", "1");
                Buildins.function().mapPut(result, "msg", "success");
            } else if (Buildins.function().equals(_it0, false)) {
                LCAP_LOGGER.info(Buildins.function().toString("获取锁超时/失败（并发操作中）"));
                Buildins.function().mapPut(result, "code", "-9");
                Buildins.function().mapPut(result, "msg", "当前领取用户过多，请稍后尝试！");
            } else {
            } 

        } 
        return result;
    } 

}
