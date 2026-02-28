package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.ReceiveStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.RecruitmentInvitationInforDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.RecruitmentInvitationInforResultStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F25685D31B49F0A153094FAFEBDB92EF; 
import com.defaulttenant.soundbridges.repository.GetRecruitmentInvitationInforCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetRecruitmentInvitationInforCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetRecruitmentInvitationInforCustomizeServiceMapper getRecruitmentInvitationInforCustomizeServiceMapper;

    public RecruitmentInvitationInforResultStructure getRecruitmentInvitationInfor(String userId) {
        List<AnonymousStructure_F25685D31B49F0A153094FAFEBDB92EF> InviterRecordList = new ArrayList<>();
        List<RecruitmentInvitationInforDataStructure> recruitmentInvitationInforList = new ArrayList<>();
        RecruitmentInvitationInforDataStructure RecruitmentInvitationInforData = new RecruitmentInvitationInforDataStructure();
        Long inviteeCompleteTaskNum = 0L;
        Long inviterObtainRewards = 0L;
        RecruitmentInvitationInforResultStructure result = new RecruitmentInvitationInforResultStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getRecruitmentInvitationInfor---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，userId:")).append(Buildins.function().toString(userId)).toString()));
        if ((Buildins.function().equals(userId, GlobalContext.getSessionVariable().currentUser.userId))) {
        } else {
            result.code = "-1"; 
            result.msg = "用户校验异常，非法请求！"; 

            return result;
        } 

        InviterRecordList = getRecruitmentInvitationInforCustomizeServiceMapper.getAnonymousStructure_F25685D31B49F0A153094FAFEBDB92EF(userId); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getRecruitmentInvitationInfor---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，InviterRecordList:")).append(Buildins.function().toString(InviterRecordList)).toString()));
        for (Long index = 0L; index < InviterRecordList.size(); index++) {
            AnonymousStructure_F25685D31B49F0A153094FAFEBDB92EF item = InviterRecordList.get(index.intValue());
            RecruitmentInvitationInforData = Buildins.function().newWithInitiation(new RecruitmentInvitationInforDataStructure(), _bean1 -> {}); 
            if (Buildins.function().hasValue(item.inviteSoundReward)) {
                RecruitmentInvitationInforData.userName = item.lCAPUser.densePhone; 
                RecruitmentInvitationInforData.taskId = item.inviteSoundReward.raTaskId; 
                RecruitmentInvitationInforData.materialConfigId = item.inviteSoundReward.raMaterialConfigId; 
                RecruitmentInvitationInforData.isrId = item.inviteSoundReward.id; 

            } else {
                RecruitmentInvitationInforData.userName = item.lCAPUser.densePhone; 
            } 

            if ((Buildins.function().hasValue(item.inviterRecord.phaseFourResults) && (Buildins.function().equals(item.inviterRecord.phaseFourResults, true)))) {
                inviteeCompleteTaskNum = (inviteeCompleteTaskNum + 1L); 
                RecruitmentInvitationInforData.inviteeTaskStatus = "1"; 
                RecruitmentInvitationInforData.isGoalUser = "1"; 
            } else {
                RecruitmentInvitationInforData.inviteeTaskStatus = "0"; 
                RecruitmentInvitationInforData.isGoalUser = "0"; 
            } 

            if (Buildins.function().hasValue(item.inviteSoundReward)) {
                RecruitmentInvitationInforData.amount = item.inviteSoundReward.amount; 
{
                    ReceiveStatusEnum _it0 = item.inviteSoundReward.receiveStatus;
                    if (Buildins.function().equals(_it0, ReceiveStatusEnum.FIELD_0)) {
                        RecruitmentInvitationInforData.inviterRewardStatus = "1"; 
                    } else if (Buildins.function().equals(_it0, ReceiveStatusEnum.FIELD_1)) {
                        RecruitmentInvitationInforData.inviterRewardStatus = "1"; 
                    } else if (Buildins.function().equals(_it0, ReceiveStatusEnum.FIELD_2)) {
                        inviterObtainRewards = (inviterObtainRewards + item.inviteSoundReward.amount); 
                        RecruitmentInvitationInforData.inviterRewardStatus = "2"; 
                    } else if (Buildins.function().equals(_it0, ReceiveStatusEnum.FIELD_3)) {
                        inviterObtainRewards = (inviterObtainRewards + item.inviteSoundReward.amount); 
                        RecruitmentInvitationInforData.inviterRewardStatus = "2"; 
                    } else if (Buildins.function().equals(_it0, ReceiveStatusEnum.FIELD_4)) {
                        RecruitmentInvitationInforData.inviterRewardStatus = "0"; 
                    } else if (Buildins.function().equals(_it0, ReceiveStatusEnum.FIELD_5)) {
                        RecruitmentInvitationInforData.inviterRewardStatus = "1"; 
                    } else {
                    } 

                } 
            } else {
                RecruitmentInvitationInforData.inviterRewardStatus = "0"; 
            } 

            if ((Buildins.function().equals(item.inviterRecord.isUpperLimit, true))) {
                RecruitmentInvitationInforData.inviterRewardStatus = "3"; 
            } else {
            } 

            Buildins.function().add(recruitmentInvitationInforList, Buildins.function().clone(RecruitmentInvitationInforData));
        } 

        result.recruitmentInvitationInforList = recruitmentInvitationInforList; 
        result.inviteRegisterNum = Buildins.function().length(recruitmentInvitationInforList); 
        result.inviteeCompleteTaskNum = inviteeCompleteTaskNum; 
        result.inviterObtainRewards = inviterObtainRewards; 
        result.code = "1"; 
        result.msg = "成功"; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getRecruitmentInvitationInfor---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result:")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
