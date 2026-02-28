package com.defaulttenant.soundbridges.service.logics; 

import com.cmnet.component.redis.tool.api.DistributedLockUtil; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ActivityResourceAllocationEntity; 
import com.defaulttenant.soundbridges.domain.entities.ActivityResourceCollectionRecordEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundMaterialConfigEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundUserSubtaskEntity; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ActivityTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.ReceiveStatusEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.RegistrationStatusEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.VerifyTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CACD5355A1D182591C8B4B78879C230; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9B3C045892B374DAEB91CC77201B55BD; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A08728781080BA0EB11666ECF73192C4; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E92A14D0F246450D62B05758F4982B75; 
import com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter.ApiReturnOfOrderAcceptStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter.ContractRootBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter.NewOrderAcceptanceBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter.PayInfoStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter.ProdInfoStructure; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.GetTimeStampService; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.SecondTimeService; 
import com.defaulttenant.soundbridges.repository.TaskCompletionRewardCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter.Property; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.IdentifierQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.compare.EqualQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.logicCalculate.AndQueryFilter; 
import com.defaulttenant.soundbridges.service.entities.ActivityResourceAllocationEntityService; 
import com.defaulttenant.soundbridges.service.entities.ActivityResourceCollectionRecordEntityService; 
import com.defaulttenant.soundbridges.service.entities.SoundMaterialConfigEntityService; 
import com.defaulttenant.soundbridges.service.entities.SoundRewardEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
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
public class TaskCompletionRewardCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private DistributedLockUtil distributedLockUtil;

    @Autowired
    private GetTimeStampService getTimeStampService;

    @Autowired
    private TaskCompletionRewardCustomizeServiceMapper taskCompletionRewardCustomizeServiceMapper;

    @Autowired
    private SoundMaterialConfigEntityService soundMaterialConfigEntityService;

    @Autowired
    private ActivityResourceAllocationEntityService activityResourceAllocationEntityService;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private SecondTimeService secondTimeService;

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private OrderAcceptCustomizeService orderAcceptCustomizeService;

    @Autowired
    private SoundRewardEntityService soundRewardEntityService;

    @Autowired
    private ActivityResourceCollectionRecordEntityService activityResourceCollectionRecordEntityService;

    public Map<String, String> taskCompletionReward(Long taskId, String userId, String materialConfigId) {
        List<AnonymousStructure_6CACD5355A1D182591C8B4B78879C230> UserEnrollmentList = new ArrayList<>();
        List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> SoundUserSubtaskList = new ArrayList<>();
        String frontTaskid = "";
        Long frontMaterialConfigId = 0L;
        SoundMaterialConfigEntity SoundMaterialConfig = new SoundMaterialConfigEntity();
        NewOrderAcceptanceBodyStructure newOrderAcceptanceBody = new NewOrderAcceptanceBodyStructure();
        ApiReturnOfOrderAcceptStructure apiRetuen = new ApiReturnOfOrderAcceptStructure();
        LambdaParamWrapper<ActivityResourceAllocationEntity> ActivityResourceAllocation = new LambdaParamWrapper<>(new ActivityResourceAllocationEntity());
        ActivityResourceCollectionRecordEntity ActivityResourceCollectionRecord = new ActivityResourceCollectionRecordEntity();
        ContractRootBodyStructure contractRootBody = new ContractRootBodyStructure();
        SoundUserSubtaskEntity SoundUserSubtask = new SoundUserSubtaskEntity();
        LambdaParamWrapper<String> phone = new LambdaParamWrapper<>("");
        SoundRewardEntity SoundRewardObj = new SoundRewardEntity();
        PayInfoStructure payInfo = new PayInfoStructure();
        String ipVerify = "";
        String timestamp = "";
        String starttime = "";
        String endtime = "";
        String waitTime = "";
        String leaseTime = "";
        String unit = "";
        Boolean lock = false;
        String lockKey = "";
        String orderSubChannelCode = "";
        String reqStr = "";
        String rspStr = "";
        Long reduceNum = 1L;
        List<AnonymousStructure_E92A14D0F246450D62B05758F4982B75> SoundRewardList = new ArrayList<>();
        Long DenseUserIdNumberSum = 0L;
        List<AnonymousStructure_A08728781080BA0EB11666ECF73192C4> DenseUserIdNumberList = new ArrayList<>();
        UserEnrollmentEntity UserEnrollment = new UserEnrollmentEntity();
        List<AnonymousStructure_9B3C045892B374DAEB91CC77201B55BD> SoundRewardList2 = new ArrayList<>();
        Long totalNum = 0L;
        List<AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788> UserCancelRecordList = new ArrayList<>();
        Long currentSMCVersion = 0L;
        Long addNum = 1L;
        Long updateBySMCVersion = 0L;
        Long currentARAVersion = 0L;
        Long updateByARAVersion = 0L;
        Map<String, String> result = new HashMap<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",taskId:")).append(Buildins.function().toString(taskId)).append(Buildins.function().toString(",userId:")).append(Buildins.function().toString(userId)).append(Buildins.function().toString(",materialConfigId:")).append(Buildins.function().toString(materialConfigId)).toString()));
        if ((Buildins.function().equals(userId, GlobalContext.getSessionVariable().currentUser.userId))) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "用户id错误，异常请求！");
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
            return result;
        } 

        lockKey = naslConfigurationComponent.getCustomConfig("distributedLock_activity"); 
        waitTime = naslConfigurationComponent.getCustomConfig("distributedLock_waitTime"); 
        leaseTime = naslConfigurationComponent.getCustomConfig("distributedLock_leaseTime"); 
        unit = naslConfigurationComponent.getCustomConfig("distributedLock_unit"); 
        lock = distributedLockUtil.tryLockWithWait(Buildins.function().convert(materialConfigId, Long.class), lockKey, Buildins.function().convert(waitTime, Long.class), Buildins.function().convert(leaseTime, Long.class), unit); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userid:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",lockKey:")).append(Buildins.function().toString(lockKey)).append(Buildins.function().toString(",lock:")).append(Buildins.function().toString(lock)).toString()));
{
            Boolean _it0 = lock;
            if (Buildins.function().equals(_it0, true)) {
                starttime = getTimeStampService.getTimeStamp(); 
                UserEnrollmentList = taskCompletionRewardCustomizeServiceMapper.getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(GlobalContext.getSessionVariable().currentUser); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，UserEnrollmentList：")).append(Buildins.function().toString(UserEnrollmentList)).toString()));
                if (((Buildins.function().notEquals(UserEnrollmentList, null)) && (Buildins.function().length(UserEnrollmentList).compareTo(0L) > 0))) {
                    UserEnrollment = Buildins.function().get(UserEnrollmentList, 0L).userEnrollment; 
                    if (((Buildins.function().equals(UserEnrollment.registrationStatus, RegistrationStatusEnum.FIELD_1)) && (Buildins.function().equals(UserEnrollment.verify, VerifyTypeEnum.FIELD_1)))) {
                        DenseUserIdNumberList = taskCompletionRewardCustomizeServiceMapper.getAnonymousStructure_A08728781080BA0EB11666ECF73192C4(UserEnrollment); 
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，DenseUserIdNumberList：")).append(Buildins.function().toString(DenseUserIdNumberList)).toString()));
                        UserCancelRecordList = taskCompletionRewardCustomizeServiceMapper.getAnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788(UserEnrollment); 
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，UserCancelRecordList：")).append(Buildins.function().toString(UserCancelRecordList)).toString()));
                        if (((Buildins.function().hasValue(DenseUserIdNumberList) && (Buildins.function().length(DenseUserIdNumberList).compareTo(1L) > 0)) || (Buildins.function().hasValue(DenseUserIdNumberList) && Buildins.function().hasValue(UserCancelRecordList)))) {
                            Buildins.function().mapPut(result, "code", "-2");
                            Buildins.function().mapPut(result, "msg", "检测到您的手机号（或认证的证件号）曾经注销，活动规定一个手机号或一个证件号只能参与一次，奖励记录下发失败!");
                            distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                            return result;
                        } else {
                        } 

                    } else {
                        Buildins.function().mapPut(result, "code", "-2");
                        Buildins.function().mapPut(result, "msg", "用户未实名或身份认证审核未通过！");
                        distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                        return result;
                    } 

                } else {
                    Buildins.function().mapPut(result, "code", "-2");
                    Buildins.function().mapPut(result, "msg", "用户认证异常，暂无法下发！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } 

                SoundUserSubtaskList = taskCompletionRewardCustomizeServiceMapper.getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(materialConfigId, GlobalContext.getSessionVariable().currentUser, taskId); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，SoundUserSubtaskList：")).append(Buildins.function().toString(SoundUserSubtaskList)).toString()));
                if (((Buildins.function().notEquals(SoundUserSubtaskList, null)) && (Buildins.function().equals(Buildins.function().length(SoundUserSubtaskList), 1L)))) {
                    SoundUserSubtask = Buildins.function().get(SoundUserSubtaskList, 0L).soundUserSubtask; 
                } else {
                    Buildins.function().mapPut(result, "code", "-3");
                    Buildins.function().mapPut(result, "msg", "查无当前任务或当前任务未完成，无法进行领取奖励！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } 

                SoundMaterialConfig = soundMaterialConfigEntityService.get(Buildins.function().convert(materialConfigId, Long.class)); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，SoundMaterialConfig：")).append(Buildins.function().toString(SoundMaterialConfig)).toString()));
                if (((Buildins.function().notEquals(SoundMaterialConfig, null)) && (Buildins.function().notEquals(SoundMaterialConfig.remainingQuantity, null)))) {
                } else {
                    Buildins.function().mapPut(result, "code", "-4");
                    Buildins.function().mapPut(result, "msg", "查无当前任务奖励配置，请稍后尝试！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } 

                reduceNum = SoundMaterialConfig.claimTimes; 
                currentSMCVersion = SoundMaterialConfig.version; 
                if ((SoundMaterialConfig.remainingQuantity.compareTo(reduceNum) >= 0)) {
                    SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity - reduceNum); 
                    SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity + reduceNum); 
                    SoundMaterialConfig.version = (currentSMCVersion + addNum); 

                    updateBySMCVersion = soundMaterialConfigEntityService.updateBy(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "activityResourceAllocationId", "version"), new AndQueryFilter().left(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "id", "id", new ColumnQueryFilter.Property("", "id"))).right(new IdentifierQueryFilter("id", SoundMaterialConfig.id))).right(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "version", "version", new ColumnQueryFilter.Property("", "version"))).right(new IdentifierQueryFilter("currentSMCVersion", currentSMCVersion)))); 
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---updateBySMCVersion:")).append(Buildins.function().toString(updateBySMCVersion)).toString()));
                    if ((updateBySMCVersion.compareTo(0L) > 0)) {
                    } else {
                        Buildins.function().mapPut(result, "code", "-6");
                        Buildins.function().mapPut(result, "msg", "当前活动火爆，请稍后重新领取！");
                        distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                        return result;
                    } 

                } else {
                    Buildins.function().mapPut(result, "code", "-5");
                    Buildins.function().mapPut(result, "msg", "当前奖励已领取完，敬请期待 下次活动！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } 

                ActivityResourceAllocation.param = activityResourceAllocationEntityService.get(SoundMaterialConfig.activityResourceAllocationId); 
                currentARAVersion = ActivityResourceAllocation.param.version; 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，ActivityResourceAllocation：")).append(Buildins.function().toString(ActivityResourceAllocation.param)).toString()));
                if (Buildins.function().hasValue(ActivityResourceAllocation.param)) {
                } else {
                    SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + reduceNum); 
                    SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - reduceNum); 
                    SoundMaterialConfig.version = currentSMCVersion; 

                    soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                    Buildins.function().mapPut(result, "code", "-6");
                    Buildins.function().mapPut(result, "msg", "无活动奖励配置！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } 

                if ((ActivityResourceAllocation.param.remainingQuantity.compareTo(reduceNum) >= 0)) {
                    ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity - reduceNum); 
                    ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity + reduceNum); 
                    ActivityResourceAllocation.param.version = (currentARAVersion + addNum); 

                    updateByARAVersion = activityResourceAllocationEntityService.updateBy(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"), new AndQueryFilter().left(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "id", "id", new ColumnQueryFilter.Property("", "id"))).right(new IdentifierQueryFilter("id", ActivityResourceAllocation.param.id))).right(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "version", "version", new ColumnQueryFilter.Property("", "version"))).right(new IdentifierQueryFilter("currentARAVersion", currentARAVersion)))); 
                    if ((updateByARAVersion.compareTo(0L) > 0)) {
                    } else {
                        SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + reduceNum); 
                        SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - reduceNum); 
                        SoundMaterialConfig.version = currentSMCVersion; 

                        soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                        Buildins.function().mapPut(result, "code", "-6");
                        Buildins.function().mapPut(result, "msg", "当前活动火爆，请稍后重新领取！");
                        distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                        return result;
                    } 

                } else {
                    SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + reduceNum); 
                    SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - reduceNum); 
                    SoundMaterialConfig.version = currentSMCVersion; 

                    soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                    Buildins.function().mapPut(result, "code", "-6");
                    Buildins.function().mapPut(result, "msg", "当前奖励已领取完，敬请期待 下次活动！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } 

                SoundRewardList = taskCompletionRewardCustomizeServiceMapper.getAnonymousStructure_E92A14D0F246450D62B05758F4982B75(materialConfigId, userId, taskId); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，SoundRewardList：")).append(Buildins.function().toString(SoundRewardList)).toString()));
                if (Buildins.function().hasValue(SoundRewardList)) {
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，请求办理，当前办理次数：")).append(Buildins.function().toString(Buildins.function().length(SoundRewardList))).toString()));
                    for (Long index = 0L; index < SoundRewardList.size(); index++) {
                        AnonymousStructure_E92A14D0F246450D62B05758F4982B75 item = SoundRewardList.get(index.intValue());
                        SoundRewardList2 = taskCompletionRewardCustomizeServiceMapper.getAnonymousStructure_9B3C045892B374DAEB91CC77201B55BD(UserEnrollment); 
                        totalNum = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("ActivityOneRewardsTotalNum"), Long.class); 
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，SoundRewardList2：")).append(Buildins.function().toString(SoundRewardList2)).append(Buildins.function().toString(",totalNum:")).append(Buildins.function().toString(totalNum)).toString()));
                        if ((Buildins.function().hasValue(SoundRewardList2) && (Buildins.function().length(SoundRewardList2).compareTo(totalNum) >= 0))) {
                            SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + reduceNum); 
                            SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - reduceNum); 
                            SoundMaterialConfig.version = currentSMCVersion; 

                            soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                            ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity + reduceNum); 
                            ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity - reduceNum); 
                            ActivityResourceAllocation.param.version = currentARAVersion; 

                            activityResourceAllocationEntityService.update(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                            Buildins.function().mapPut(result, "code", "-8");
                            Buildins.function().mapPut(result, "msg", "奖励金领取次数已达上限，无法领取！");
                            distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                            return result;
                        } else {
                        } 

                        SoundRewardObj = item.soundReward; 
{
                            ReceiveStatusEnum _it1 = SoundRewardObj.receiveStatus;
                            if (Buildins.function().equals(_it1, ReceiveStatusEnum.FIELD_1)) {
                                SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + 1L); 
                                SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - 1L); 
                                SoundMaterialConfig.version = currentSMCVersion; 

                                soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                                ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity + 1L); 
                                ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity - 1L); 
                                ActivityResourceAllocation.param.version = currentARAVersion; 

                                activityResourceAllocationEntityService.update(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                                if ((Buildins.function().equals(Buildins.function().length(SoundRewardList), (index + 1L)))) {
                                    Buildins.function().mapPut(result, "code", "-8");
                                    Buildins.function().mapPut(result, "msg", "奖励下发中，无法重复下发领取！");
                                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                                    return result;
                                } else {
                                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，已下发中：")).append(Buildins.function().toString(Buildins.function().length(SoundRewardList))).toString()));
                                } 

                            } else if (Buildins.function().equals(_it1, ReceiveStatusEnum.FIELD_2)) {
                                SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + 1L); 
                                SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - 1L); 
                                SoundMaterialConfig.version = currentSMCVersion; 

                                soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                                ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity + 1L); 
                                ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity - 1L); 
                                ActivityResourceAllocation.param.version = currentARAVersion; 

                                activityResourceAllocationEntityService.update(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                                if ((Buildins.function().equals(Buildins.function().length(SoundRewardList), (index + 1L)))) {
                                    Buildins.function().mapPut(result, "code", "-8");
                                    Buildins.function().mapPut(result, "msg", "奖励已下发，无法重复下发领取！");
                                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                                    return result;
                                } else {
                                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，已下发：")).append(Buildins.function().toString(Buildins.function().length(SoundRewardList))).toString()));
                                } 

                            } else if (Buildins.function().equals(_it1, ReceiveStatusEnum.FIELD_3)) {
                                SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + 1L); 
                                SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - 1L); 
                                SoundMaterialConfig.version = currentSMCVersion; 

                                soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                                ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity + 1L); 
                                ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity - 1L); 
                                ActivityResourceAllocation.param.version = currentARAVersion; 

                                activityResourceAllocationEntityService.update(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                                if ((Buildins.function().equals(Buildins.function().length(SoundRewardList), (index + 1L)))) {
                                    Buildins.function().mapPut(result, "code", "-8");
                                    Buildins.function().mapPut(result, "msg", "奖励已过期，无法下发领取！");
                                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                                    return result;
                                } else {
                                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，已过期：")).append(Buildins.function().toString(Buildins.function().length(SoundRewardList))).toString()));
                                } 

                            } else if (Buildins.function().equals(_it1, ReceiveStatusEnum.FIELD_4)) {
                                SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + 1L); 
                                SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - 1L); 
                                SoundMaterialConfig.version = currentSMCVersion; 

                                soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                                ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity + 1L); 
                                ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity - 1L); 
                                ActivityResourceAllocation.param.version = currentARAVersion; 

                                activityResourceAllocationEntityService.update(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                                if ((Buildins.function().equals(Buildins.function().length(SoundRewardList), (index + 1L)))) {
                                    Buildins.function().mapPut(result, "code", "-8");
                                    Buildins.function().mapPut(result, "msg", "奖励未完成，无法下发领取！");
                                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                                    return result;
                                } else {
                                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，未完成：")).append(Buildins.function().toString(Buildins.function().length(SoundRewardList))).toString()));
                                } 

                            } else {
                                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，请求办理，开始办理，SoundRewardObj：")).append(Buildins.function().toString(SoundRewardObj)).toString()));
                                phone.param = aesDecService.aesDec(Buildins.function().get(UserEnrollmentList, 0L).userEnrollment.userPhone); 
                                timestamp = secondTimeService.secondTime(); 
                                orderSubChannelCode = ActivityResourceAllocation.param.subChannelCode; 
                                contractRootBody.channelNo = getTraIdService.getTraId(); 
                                contractRootBody.phone = phone.param; 
                                contractRootBody.salesId = ActivityResourceAllocation.param.salesId; 
                                contractRootBody.salesName = ActivityResourceAllocation.param.salesName; 
                                contractRootBody.acceptTime = timestamp; 
                                contractRootBody.dealType = "0"; 
                                contractRootBody.isPay = "0"; 
                                contractRootBody.prodInfo = Buildins.function().newWithInitiation(new ArrayList<ProdInfoStructure>(), _list1 -> {
    _list1.add(Buildins.function().newWithInitiation(new ProdInfoStructure(), _bean2 -> {
    _bean2.prodName = ActivityResourceAllocation.param.prodName; 
    _bean2.prodId = Buildins.function().fromString(ActivityResourceAllocation.param.prodId, Long.class); 
    _bean2.quantity = 1L; 
    _bean2.serverNum = phone.param; 
} ));
} ); 
                                contractRootBody.marketingCode = ActivityResourceAllocation.param.marketingCode; 
                                contractRootBody.channelCode = orderSubChannelCode; 

                                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，contractRootBody：")).append(Buildins.function().toString(contractRootBody)).toString()));
                                apiRetuen = orderAcceptCustomizeService.orderAccept(contractRootBody, GlobalContext.getSessionVariable().currentUser.userId, ActivityResourceAllocation.param.channelCode); 
                                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，apiRetuen：")).append(Buildins.function().toString(apiRetuen)).toString()));
                                SoundRewardObj.receiveStatus = ReceiveStatusEnum.FIELD_1; 
                                soundRewardEntityService.update(SoundRewardObj, Arrays.asList("id", "receiveStatus"));
                                reqStr = JacksonUtils.toJson(contractRootBody); 
                                rspStr = JacksonUtils.toJson(apiRetuen); 
                                if (Buildins.function().hasValue(apiRetuen)) {
                                    if ((Buildins.function().equals(apiRetuen.contractRoot.body.resultCode, "0000"))) {
                                        ActivityResourceCollectionRecord.userId = GlobalContext.getSessionVariable().currentUser.userId; 
                                        ActivityResourceCollectionRecord.activityResourceId = ActivityResourceAllocation.param.id; 
                                        ActivityResourceCollectionRecord.taskId = taskId; 
                                        ActivityResourceCollectionRecord.taskStageId = Buildins.function().fromString(materialConfigId, Long.class); 
                                        ActivityResourceCollectionRecord.channelNo = contractRootBody.channelNo; 
                                        ActivityResourceCollectionRecord.orderNo = apiRetuen.contractRoot.body.orderNo; 
                                        ActivityResourceCollectionRecord.soundRewardId = SoundRewardObj.id; 
                                        ActivityResourceCollectionRecord.requestParameter = reqStr; 
                                        ActivityResourceCollectionRecord.responseParameter = rspStr; 
                                        ActivityResourceCollectionRecord.type = ActivityTypeEnum.FIELD_1; 
                                        ActivityResourceCollectionRecord.status = "1"; 

                                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，ActivityResourceCollectionRecord：")).append(Buildins.function().toString(ActivityResourceCollectionRecord)).toString()));
                                        activityResourceCollectionRecordEntityService.create(ActivityResourceCollectionRecord);
                                    } else {
                                        SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + 1L); 
                                        SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - 1L); 
                                        SoundMaterialConfig.version = currentSMCVersion; 

                                        soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                                        ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity + 1L); 
                                        ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity - 1L); 
                                        ActivityResourceAllocation.param.version = currentARAVersion; 

                                        activityResourceAllocationEntityService.update(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                                        SoundRewardObj.receiveStatus = ReceiveStatusEnum.FIELD_5; 
                                        soundRewardEntityService.update(SoundRewardObj, Arrays.asList("id", "receiveStatus"));
                                        ActivityResourceCollectionRecord.userId = GlobalContext.getSessionVariable().currentUser.userId; 
                                        ActivityResourceCollectionRecord.activityResourceId = ActivityResourceAllocation.param.id; 
                                        ActivityResourceCollectionRecord.claimStatus = "-1"; 
                                        ActivityResourceCollectionRecord.taskId = taskId; 
                                        ActivityResourceCollectionRecord.taskStageId = Buildins.function().fromString(materialConfigId, Long.class); 
                                        ActivityResourceCollectionRecord.channelNo = contractRootBody.channelNo; 
                                        ActivityResourceCollectionRecord.orderNo = apiRetuen.contractRoot.body.orderNo; 
                                        ActivityResourceCollectionRecord.soundRewardId = SoundRewardObj.id; 
                                        ActivityResourceCollectionRecord.statusMsg = new StringBuilder().append(Buildins.function().toString("请求接口失败：")).append(Buildins.function().toString(apiRetuen.contractRoot.body.resultMsg)).toString(); 
                                        ActivityResourceCollectionRecord.requestParameter = reqStr; 
                                        ActivityResourceCollectionRecord.responseParameter = rspStr; 
                                        ActivityResourceCollectionRecord.type = ActivityTypeEnum.FIELD_1; 
                                        ActivityResourceCollectionRecord.status = "0"; 

                                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，ActivityResourceCollectionRecord：")).append(Buildins.function().toString(ActivityResourceCollectionRecord)).toString()));
                                        activityResourceCollectionRecordEntityService.create(ActivityResourceCollectionRecord);
                                        Buildins.function().mapPut(result, "code", "-7");
                                        Buildins.function().mapPut(result, "msg", apiRetuen.contractRoot.body.resultMsg);
                                    } 

                                } else {
                                    ActivityResourceCollectionRecord.userId = GlobalContext.getSessionVariable().currentUser.userId; 
                                    ActivityResourceCollectionRecord.activityResourceId = ActivityResourceAllocation.param.id; 
                                    ActivityResourceCollectionRecord.claimStatus = "-2"; 
                                    ActivityResourceCollectionRecord.taskId = taskId; 
                                    ActivityResourceCollectionRecord.taskStageId = Buildins.function().fromString(materialConfigId, Long.class); 
                                    ActivityResourceCollectionRecord.channelNo = contractRootBody.channelNo; 
                                    ActivityResourceCollectionRecord.soundRewardId = SoundRewardObj.id; 
                                    ActivityResourceCollectionRecord.statusMsg = new StringBuilder().append(Buildins.function().toString("请求接口失败：")).append(Buildins.function().toString(apiRetuen)).toString(); 
                                    ActivityResourceCollectionRecord.requestParameter = reqStr; 
                                    ActivityResourceCollectionRecord.responseParameter = rspStr; 
                                    ActivityResourceCollectionRecord.type = ActivityTypeEnum.FIELD_1; 
                                    ActivityResourceCollectionRecord.status = "-1"; 

                                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，ActivityResourceCollectionRecord：")).append(Buildins.function().toString(ActivityResourceCollectionRecord)).toString()));
                                    activityResourceCollectionRecordEntityService.create(ActivityResourceCollectionRecord);
                                    Buildins.function().mapPut(result, "code", "-7");
                                    Buildins.function().mapPut(result, "msg", "下发奖励异常，下发失败！");
                                } 

                            } 

                        } 
                    } 

                    Buildins.function().mapPut(result, "code", "1");
                    Buildins.function().mapPut(result, "msg", "success");
                } else {
                    SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + reduceNum); 
                    SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - reduceNum); 
                    SoundMaterialConfig.version = currentSMCVersion; 

                    soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                    ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity + reduceNum); 
                    ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity - reduceNum); 
                    ActivityResourceAllocation.param.version = currentARAVersion; 

                    activityResourceAllocationEntityService.update(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity", "version"));
                    Buildins.function().mapPut(result, "code", "-8");
                    Buildins.function().mapPut(result, "msg", "无奖励金记录，无法领取！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } 

                endtime = getTimeStampService.getTimeStamp(); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).append(Buildins.function().toString("，starttime:")).append(Buildins.function().toString(starttime)).append(Buildins.function().toString(",endtime:")).append(Buildins.function().toString(endtime)).toString()));
                distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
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
