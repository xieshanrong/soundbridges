package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ActivityResourceCollectionRecordEntity; 
import com.defaulttenant.soundbridges.domain.entities.InviteSoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.entities.InviterRecordEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ActivityTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.ReceiveStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.OrderCallbackRepStructure; 
import com.defaulttenant.soundbridges.domain.structure.OrderCallbackRespStructure; 
import com.defaulttenant.soundbridges.domain.structure.OrderListStructureStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.OrderAsynCallbackCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.ActivityResourceCollectionRecordEntityService; 
import com.defaulttenant.soundbridges.service.entities.InviteSoundRewardEntityService; 
import com.defaulttenant.soundbridges.service.entities.InviterRecordEntityService; 
import com.defaulttenant.soundbridges.service.entities.SoundRewardEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class OrderAsynCallbackCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private OrderAsynCallbackCustomizeServiceMapper orderAsynCallbackCustomizeServiceMapper;

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private ActivityResourceCollectionRecordEntityService activityResourceCollectionRecordEntityService;

    @Autowired
    private SoundRewardEntityService soundRewardEntityService;

    @Autowired
    private InviterRecordEntityService inviterRecordEntityService;

    @Autowired
    private AutomaticTrainingCustomizeService automaticTrainingCustomizeService;

    @Autowired
    private InviteSoundRewardEntityService inviteSoundRewardEntityService;

    public OrderCallbackRespStructure orderAsynCallback(OrderCallbackRepStructure vo) {
        LambdaParamWrapper<OrderCallbackRepStructure> voWrapper = new LambdaParamWrapper<>(vo);
        ActivityResourceCollectionRecordEntity ActivityResourceCollectionRecord = new ActivityResourceCollectionRecordEntity();
        SoundRewardEntity SoundReward = new SoundRewardEntity();
        ReceiveStatusEnum reveiveStaus = null;
        List<AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3> InviterRecordList = new ArrayList<>();
        InviterRecordEntity InviterRecord = new InviterRecordEntity();
        String materialConfigId = "";
        InviteSoundRewardEntity InviteSoundReward = new InviteSoundRewardEntity();
        String phone = "";
        List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> userlist = new ArrayList<>();
        LambdaParamWrapper<String> userid = new LambdaParamWrapper<>("");
        OrderCallbackRespStructure result = new OrderCallbackRespStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("OrderAsynCallback---channelNo： ")).append(Buildins.function().toString(voWrapper.param.channelNo)).toString()));
        ActivityResourceCollectionRecord = orderAsynCallbackCustomizeServiceMapper.getSql1(voWrapper.param); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("OrderAsynCallback---channelNo：")).append(Buildins.function().toString(voWrapper.param.channelNo)).append(Buildins.function().toString(": ActivityResourceCollectionRecord：")).append(Buildins.function().toString(ActivityResourceCollectionRecord)).toString()));
        if (Buildins.function().hasValue(ActivityResourceCollectionRecord)) {
            for (Long index = 0L; index < voWrapper.param.orderList.size(); index++) {
                OrderListStructureStructure item = voWrapper.param.orderList.get(index.intValue());
                phone = aesEncService.aesEnc(item.serverNum); 
                item.serverNum = Buildins.function().clone(phone); 
                if ((Buildins.function().equals(item.orderId, ActivityResourceCollectionRecord.orderNo))) {
                    ActivityResourceCollectionRecord.claimStatus = item.mainStatus; 
                    ActivityResourceCollectionRecord.resultTime = Buildins.function().currDateTime("global"); 
                    ActivityResourceCollectionRecord.statusMsg = voWrapper.param.statusMsg; 
                    ActivityResourceCollectionRecord.status = voWrapper.param.status; 
                    ActivityResourceCollectionRecord.orderCallback = JacksonUtils.toJson(voWrapper.param); 

{
                        String _it0 = item.mainStatus;
                        if (Buildins.function().equals(_it0, "5")) {
                            reveiveStaus = ReceiveStatusEnum.FIELD_2; 
                        } else {
                            reveiveStaus = ReceiveStatusEnum.FIELD_5; 
                        } 

                    } 
                    break; 
                } else {
                } 

            } 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("OrderAsynCallback--- channelNo：")).append(Buildins.function().toString(voWrapper.param.channelNo)).append(Buildins.function().toString(",vo1：")).append(Buildins.function().toString(JacksonUtils.toJson(voWrapper.param))).toString()));
            activityResourceCollectionRecordEntityService.update(ActivityResourceCollectionRecord, Arrays.asList("id", "claimStatus", "resultTime", "orderCallback"));
{
                ActivityTypeEnum _it1 = ActivityResourceCollectionRecord.type;
                if (Buildins.function().equals(_it1, ActivityTypeEnum.FIELD_1)) {
                    SoundReward = soundRewardEntityService.get(ActivityResourceCollectionRecord.soundRewardId); 
                    SoundReward.receiveStatus = reveiveStaus; 
                    SoundReward.rewardTime = ActivityResourceCollectionRecord.resultTime; 

                    soundRewardEntityService.update(SoundReward, Arrays.asList("id", "receiveStatus", "rewardTime"));
{
                        ReceiveStatusEnum _it2 = reveiveStaus;
                        if (Buildins.function().equals(_it2, ReceiveStatusEnum.FIELD_2)) {
                            InviterRecordList = orderAsynCallbackCustomizeServiceMapper.getAnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3(ActivityResourceCollectionRecord); 
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("OrderAsynCallback--- channelNo：")).append(Buildins.function().toString(voWrapper.param.channelNo)).append(Buildins.function().toString(",InviterRecordList：")).append(Buildins.function().toString(JacksonUtils.toJson(InviterRecordList))).toString()));
                            if ((Buildins.function().hasValue(InviterRecordList) && (Buildins.function().equals(Buildins.function().length(InviterRecordList), 1L)))) {
                                materialConfigId = new StringBuilder().append(Buildins.function().toString(ActivityResourceCollectionRecord.taskStageId)).toString(); 
                                InviterRecord = Buildins.function().get(InviterRecordList, 0L).inviterRecord; 
                                if ((Buildins.function().equals(materialConfigId, InviterRecord.phaseOneId))) {
                                    InviterRecord.phaseOneClaim = true; 
                                    InviterRecord.isAnthClaim = true; 

                                    inviterRecordEntityService.update(InviterRecord, Arrays.asList("id", "phaseOneClaim", "isAnthClaim"));
                                } else if ((Buildins.function().equals(materialConfigId, InviterRecord.phaseTwoId))) {
                                    InviterRecord.phaseTwoClaim = true; 
                                    InviterRecord.isAnthClaim = true; 

                                    inviterRecordEntityService.update(InviterRecord, Arrays.asList("id", "phaseTwoClaim", "isAnthClaim"));
                                } else if ((Buildins.function().equals(materialConfigId, InviterRecord.phaseThreeId))) {
                                    InviterRecord.phaseThreeClaim = true; 
                                    InviterRecord.isAnthClaim = true; 

                                    inviterRecordEntityService.update(InviterRecord, Arrays.asList("id", "phaseThreeClaim", "isAnthClaim"));
                                } else if ((Buildins.function().equals(ActivityResourceCollectionRecord.taskId, InviterRecord.phaseTaskId))) {
                                    InviterRecord.phaseFourIdClaim = true; 
                                    InviterRecord.isAnthClaim = true; 

                                    inviterRecordEntityService.update(InviterRecord, Arrays.asList("id", "isAnthClaim", "phaseFourIdClaim"));
                                } 

                            } else {
                            } 

                        } else {
                        } 

                    } 
                    automaticTrainingCustomizeService.automaticTraining(ActivityResourceCollectionRecord.userId);
                } else if (Buildins.function().equals(_it1, ActivityTypeEnum.FIELD_2)) {
                    InviteSoundReward = inviteSoundRewardEntityService.get(ActivityResourceCollectionRecord.soundRewardId); 
                    InviteSoundReward.receiveStatus = reveiveStaus; 
                    InviteSoundReward.rewardTime = ActivityResourceCollectionRecord.resultTime; 

                    inviteSoundRewardEntityService.update(InviteSoundReward, Arrays.asList("id", "receiveStatus", "rewardTime"));
                } else {
                } 

            } 
        } else {
            for (Long index = 0L; index < voWrapper.param.orderList.size(); index++) {
                LambdaParamWrapper<OrderListStructureStructure> item = new LambdaParamWrapper<>(voWrapper.param.orderList.get(index.intValue()));
                phone = aesEncService.aesEnc(item.param.serverNum); 
                userlist = orderAsynCallbackCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(phone); 
                if (Buildins.function().hasValue(userlist)) {
                    userid.param = Buildins.function().get(userlist, 0L).lCAPUser.userId; 
                } else {
                } 

                item.param.serverNum = Buildins.function().clone(phone); 
                ActivityResourceCollectionRecord = Buildins.function().newWithInitiation(new ActivityResourceCollectionRecordEntity(), _bean1 -> {
    _bean1.claimStatus = item.param.mainStatus; 
    _bean1.resultTime = Buildins.function().currDateTime("global"); 
    _bean1.channelNo = voWrapper.param.channelNo; 
    _bean1.orderNo = item.param.orderId; 
    _bean1.statusMsg = voWrapper.param.statusMsg; 
    _bean1.status = voWrapper.param.status; 
    _bean1.orderCallback = JacksonUtils.toJson(voWrapper.param); 
    _bean1.userId = userid.param; 
} ); 
                activityResourceCollectionRecordEntityService.create(ActivityResourceCollectionRecord);
            } 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("OrderAsynCallback--- channelNo：")).append(Buildins.function().toString(voWrapper.param.channelNo)).append(Buildins.function().toString(",vo2：")).append(Buildins.function().toString(JacksonUtils.toJson(voWrapper.param))).toString()));
        } 

        result.msgType = "OrderStatusNotifyResp"; 
        result.msgVer = "1.0"; 
        result.returnCode = "0"; 
        result.returnMsg = "success"; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("OrderAsynCallback-----userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("result：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
