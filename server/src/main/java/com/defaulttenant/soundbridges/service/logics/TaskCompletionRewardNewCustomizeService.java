package com.defaulttenant.soundbridges.service.logics; 

import com.cmnet.component.redis.tool.api.DistributedLockUtil; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ActivityResourceAllocationEntity; 
import com.defaulttenant.soundbridges.domain.entities.ActivityResourceCollectionRecordEntity; 
import com.defaulttenant.soundbridges.domain.entities.InviteSoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.entities.SoundMaterialConfigEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundUserSubtaskEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ActivityTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.ReceiveStatusEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.TaskStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_67835270F457EE7C5D91A9E0E05035B7; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter.ApiReturnOfOrderAcceptStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter.ContractRootBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter.NewOrderAcceptanceBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter.PayInfoStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter.ProdInfoStructure; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.GetTimeStampService; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.SecondTimeService; 
import com.defaulttenant.soundbridges.repository.TaskCompletionRewardNewCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.ActivityResourceAllocationEntityService; 
import com.defaulttenant.soundbridges.service.entities.ActivityResourceCollectionRecordEntityService; 
import com.defaulttenant.soundbridges.service.entities.InviteSoundRewardEntityService; 
import com.defaulttenant.soundbridges.service.entities.SoundMaterialConfigEntityService; 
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
public class TaskCompletionRewardNewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private DistributedLockUtil distributedLockUtil;

    @Autowired
    private GetTimeStampService getTimeStampService;

    @Autowired
    private SoundMaterialConfigEntityService soundMaterialConfigEntityService;

    @Autowired
    private ActivityResourceAllocationEntityService activityResourceAllocationEntityService;

    @Autowired
    private TaskCompletionRewardNewCustomizeServiceMapper taskCompletionRewardNewCustomizeServiceMapper;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private SecondTimeService secondTimeService;

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private OrderAcceptCustomizeService orderAcceptCustomizeService;

    @Autowired
    private InviteSoundRewardEntityService inviteSoundRewardEntityService;

    @Autowired
    private ActivityResourceCollectionRecordEntityService activityResourceCollectionRecordEntityService;

    public Map<String, String> taskCompletionRewardNew(Long taskId, String userId, String materialConfigId, String isrId) {
        String UserEnrollmentList = "";
        String SoundUserSubtaskList = "";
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
        InviteSoundRewardEntity InviteSoundReward = new InviteSoundRewardEntity();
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
        List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> LCAPUserList = new ArrayList<>();
        LCAPUser LCAPUser = new LCAPUser();
        Long DenseUserIdNumberSum = 0L;
        Long totalNum = 0L;
        List<AnonymousStructure_67835270F457EE7C5D91A9E0E05035B7> InviteSoundReward2 = new ArrayList<>();
        Map<String, String> result = new HashMap<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",taskId:")).append(Buildins.function().toString(taskId)).append(Buildins.function().toString(",userId:")).append(Buildins.function().toString(userId)).append(Buildins.function().toString(",materialConfigId:")).append(Buildins.function().toString(materialConfigId)).toString()));
        if ((Buildins.function().equals(userId, GlobalContext.getSessionVariable().currentUser.userId))) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "用户id错误，异常请求！");
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
            return result;
        } 

        lockKey = naslConfigurationComponent.getCustomConfig("distributedLock_activity"); 
        waitTime = naslConfigurationComponent.getCustomConfig("distributedLock_waitTime"); 
        leaseTime = naslConfigurationComponent.getCustomConfig("distributedLock_leaseTime"); 
        unit = naslConfigurationComponent.getCustomConfig("distributedLock_unit"); 
        lock = distributedLockUtil.tryLockWithWait(Buildins.function().convert(materialConfigId, Long.class), lockKey, Buildins.function().convert(waitTime, Long.class), Buildins.function().convert(leaseTime, Long.class), unit); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userid:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",lockKey:")).append(Buildins.function().toString(lockKey)).append(Buildins.function().toString(",lock:")).append(Buildins.function().toString(lock)).toString()));
{
            Boolean _it0 = lock;
            if (Buildins.function().equals(_it0, true)) {
                starttime = getTimeStampService.getTimeStamp(); 
                SoundMaterialConfig = soundMaterialConfigEntityService.get(Buildins.function().convert(materialConfigId, Long.class)); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，SoundMaterialConfig：")).append(Buildins.function().toString(SoundMaterialConfig)).toString()));
                if (((Buildins.function().notEquals(SoundMaterialConfig, null)) && (Buildins.function().notEquals(SoundMaterialConfig.remainingQuantity, null)))) {
                } else {
                    Buildins.function().mapPut(result, "code", "-4");
                    Buildins.function().mapPut(result, "msg", "查无当前任务奖励配置，请稍后尝试！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } 

                if (((Buildins.function().notEquals(SoundMaterialConfig, null)) && (Buildins.function().equals(SoundMaterialConfig.status, TaskStatusEnum.FIELD_1)))) {
                } else {
                    Buildins.function().mapPut(result, "code", "-4");
                    Buildins.function().mapPut(result, "msg", "查无当前任务奖励配置，请稍后尝试！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } 

                if ((SoundMaterialConfig.remainingQuantity.compareTo(1L) >= 0)) {
                    SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity - 1L); 
                    SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity + 1L); 

                    soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                } else {
                    Buildins.function().mapPut(result, "code", "-5");
                    Buildins.function().mapPut(result, "msg", "当前奖励已领取完，敬请期待 下次活动！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } 

                ActivityResourceAllocation.param = activityResourceAllocationEntityService.get(SoundMaterialConfig.activityResourceAllocationId); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，ActivityResourceAllocation：")).append(Buildins.function().toString(ActivityResourceAllocation.param)).toString()));
                if (Buildins.function().hasValue(ActivityResourceAllocation.param)) {
                } else {
                    SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + 1L); 
                    SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - 1L); 

                    soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                    Buildins.function().mapPut(result, "code", "-6");
                    Buildins.function().mapPut(result, "msg", "无活动奖励配置！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } 

                if ((ActivityResourceAllocation.param.remainingQuantity.compareTo(1L) >= 0)) {
                    ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity - 1L); 
                    ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity + 1L); 

                    activityResourceAllocationEntityService.update(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                } else {
                    SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + 1L); 
                    SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - 1L); 

                    soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                    Buildins.function().mapPut(result, "code", "-6");
                    Buildins.function().mapPut(result, "msg", "当前奖励已领取完，敬请期待 下次活动！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } 

                InviteSoundReward = taskCompletionRewardNewCustomizeServiceMapper.getSql1(GlobalContext.getSessionVariable().currentUser, materialConfigId, isrId, taskId); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，InviteSoundReward：")).append(Buildins.function().toString(InviteSoundReward)).toString()));
                if (Buildins.function().hasValue(InviteSoundReward)) {
{
                        ReceiveStatusEnum _it1 = InviteSoundReward.receiveStatus;
                        if (Buildins.function().equals(_it1, ReceiveStatusEnum.FIELD_1)) {
                            SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + 1L); 
                            SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - 1L); 

                            soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                            ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity + 1L); 
                            ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity - 1L); 

                            activityResourceAllocationEntityService.update(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                            Buildins.function().mapPut(result, "code", "-8");
                            Buildins.function().mapPut(result, "msg", "奖励下发中，无法重复下发领取！");
                            distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                            return result;
                        } else if (Buildins.function().equals(_it1, ReceiveStatusEnum.FIELD_2)) {
                            SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + 1L); 
                            SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - 1L); 

                            soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                            ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity + 1L); 
                            ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity - 1L); 

                            activityResourceAllocationEntityService.update(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                            Buildins.function().mapPut(result, "code", "-8");
                            Buildins.function().mapPut(result, "msg", "奖励已下发，无法重复下发领取！");
                            distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                            return result;
                        } else if (Buildins.function().equals(_it1, ReceiveStatusEnum.FIELD_3)) {
                            SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + 1L); 
                            SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - 1L); 

                            soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                            ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity + 1L); 
                            ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity - 1L); 

                            activityResourceAllocationEntityService.update(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                            Buildins.function().mapPut(result, "code", "-8");
                            Buildins.function().mapPut(result, "msg", "奖励已过期，无法下发领取！");
                            distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                            return result;
                        } else if (Buildins.function().equals(_it1, ReceiveStatusEnum.FIELD_4)) {
                            SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + 1L); 
                            SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - 1L); 

                            soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                            ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity + 1L); 
                            ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity - 1L); 

                            activityResourceAllocationEntityService.update(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                            Buildins.function().mapPut(result, "code", "-8");
                            Buildins.function().mapPut(result, "msg", "奖励未完成，无法下发领取！");
                            distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                            return result;
                        } else {
                        } 

                    } 
                } else {
                    SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + 1L); 
                    SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - 1L); 

                    soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                    ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity + 1L); 
                    ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity - 1L); 

                    activityResourceAllocationEntityService.update(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                    Buildins.function().mapPut(result, "code", "-8");
                    Buildins.function().mapPut(result, "msg", "无奖励金记录，无法领取！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } 

                LCAPUserList = taskCompletionRewardNewCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(userId); 
                if (Buildins.function().hasValue(LCAPUserList)) {
                    LCAPUser = Buildins.function().get(LCAPUserList, 0L).lCAPUser; 
                } else {
                } 

                InviteSoundReward2 = taskCompletionRewardNewCustomizeServiceMapper.getAnonymousStructure_67835270F457EE7C5D91A9E0E05035B7(LCAPUser); 
                totalNum = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("ActivityTwoRewardsTotalNum"), Long.class); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，InviteSoundReward2：")).append(Buildins.function().toString(InviteSoundReward2)).append(Buildins.function().toString(",totalNum:")).append(Buildins.function().toString(totalNum)).toString()));
                if ((Buildins.function().hasValue(InviteSoundReward2) && (Buildins.function().length(InviteSoundReward2).compareTo(totalNum) >= 0))) {
                    SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + 1L); 
                    SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - 1L); 

                    soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                    ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity + 1L); 
                    ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity - 1L); 

                    activityResourceAllocationEntityService.update(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                    Buildins.function().mapPut(result, "code", "-8");
                    Buildins.function().mapPut(result, "msg", "奖励金领取次数已达上限，无法领取！");
                    distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
                    return result;
                } else {
                } 

                phone.param = aesDecService.aesDec(LCAPUser.phone); 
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

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，contractRootBody：")).append(Buildins.function().toString(contractRootBody)).toString()));
                apiRetuen = orderAcceptCustomizeService.orderAccept(contractRootBody, GlobalContext.getSessionVariable().currentUser.userId, ActivityResourceAllocation.param.channelCode); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，apiRetuen：")).append(Buildins.function().toString(apiRetuen)).toString()));
                InviteSoundReward.receiveStatus = ReceiveStatusEnum.FIELD_1; 
                inviteSoundRewardEntityService.update(InviteSoundReward, Arrays.asList("id", "receiveStatus"));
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
                        ActivityResourceCollectionRecord.soundRewardId = InviteSoundReward.id; 
                        ActivityResourceCollectionRecord.requestParameter = reqStr; 
                        ActivityResourceCollectionRecord.responseParameter = rspStr; 
                        ActivityResourceCollectionRecord.type = ActivityTypeEnum.FIELD_2; 
                        ActivityResourceCollectionRecord.status = "1"; 

                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，ActivityResourceCollectionRecord：")).append(Buildins.function().toString(ActivityResourceCollectionRecord)).toString()));
                        activityResourceCollectionRecordEntityService.create(ActivityResourceCollectionRecord);
                        Buildins.function().mapPut(result, "code", "1");
                        Buildins.function().mapPut(result, "msg", "success");
                    } else {
                        SoundMaterialConfig.remainingQuantity = (SoundMaterialConfig.remainingQuantity + 1L); 
                        SoundMaterialConfig.issuedQuantity = (SoundMaterialConfig.issuedQuantity - 1L); 

                        soundMaterialConfigEntityService.update(SoundMaterialConfig, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                        ActivityResourceAllocation.param.remainingQuantity = (ActivityResourceAllocation.param.remainingQuantity + 1L); 
                        ActivityResourceAllocation.param.issuedQuantity = (ActivityResourceAllocation.param.issuedQuantity - 1L); 

                        activityResourceAllocationEntityService.update(ActivityResourceAllocation.param, Arrays.asList("id", "remainingQuantity", "issuedQuantity"));
                        InviteSoundReward.receiveStatus = ReceiveStatusEnum.FIELD_5; 
                        inviteSoundRewardEntityService.update(InviteSoundReward, Arrays.asList("id", "receiveStatus"));
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionRewardNew---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，ActivityResourceCollectionRecord：")).append(Buildins.function().toString(ActivityResourceCollectionRecord)).toString()));
                        ActivityResourceCollectionRecord.userId = GlobalContext.getSessionVariable().currentUser.userId; 
                        ActivityResourceCollectionRecord.activityResourceId = ActivityResourceAllocation.param.id; 
                        ActivityResourceCollectionRecord.claimStatus = "-1"; 
                        ActivityResourceCollectionRecord.taskId = taskId; 
                        ActivityResourceCollectionRecord.taskStageId = Buildins.function().fromString(materialConfigId, Long.class); 
                        ActivityResourceCollectionRecord.channelNo = contractRootBody.channelNo; 
                        ActivityResourceCollectionRecord.orderNo = apiRetuen.contractRoot.body.orderNo; 
                        ActivityResourceCollectionRecord.statusMsg = new StringBuilder().append(Buildins.function().toString("请求接口失败：")).append(Buildins.function().toString(apiRetuen.contractRoot.body.resultMsg)).toString(); 
                        ActivityResourceCollectionRecord.requestParameter = reqStr; 
                        ActivityResourceCollectionRecord.responseParameter = rspStr; 
                        ActivityResourceCollectionRecord.status = "0"; 
                        ActivityResourceCollectionRecord.soundRewardId = InviteSoundReward.id; 
                        ActivityResourceCollectionRecord.type = ActivityTypeEnum.FIELD_2; 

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
                    ActivityResourceCollectionRecord.soundRewardId = InviteSoundReward.id; 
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

                endtime = getTimeStampService.getTimeStamp(); 
                distributedLockUtil.releaseLock(Buildins.function().convert(materialConfigId, Long.class), lockKey);
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).append(Buildins.function().toString("，starttime:")).append(Buildins.function().toString(starttime)).append(Buildins.function().toString(",endtime:")).append(Buildins.function().toString(endtime)).toString()));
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
