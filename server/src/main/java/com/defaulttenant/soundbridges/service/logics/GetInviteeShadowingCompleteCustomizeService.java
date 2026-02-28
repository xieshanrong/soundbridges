package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.ReceiveStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.GetInviteeShadowingCompleteDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.GetInviteeShadowingCompleteReturnStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_55EC0DD15733B10FBBC540DC36B44C21; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_59EC12BC2252C231E768B533AE72CDF6; 
import com.defaulttenant.soundbridges.repository.GetInviteeShadowingCompleteCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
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
public class GetInviteeShadowingCompleteCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetInviteeShadowingCompleteCustomizeServiceMapper getInviteeShadowingCompleteCustomizeServiceMapper;

    public GetInviteeShadowingCompleteReturnStructure getInviteeShadowingComplete(String userId) {
        List<AnonymousStructure_55EC0DD15733B10FBBC540DC36B44C21> list = new ArrayList<>();
        String newList = "";
        GetInviteeShadowingCompleteDataStructure GetInviteeShadowingCompleteData = new GetInviteeShadowingCompleteDataStructure();
        List<GetInviteeShadowingCompleteDataStructure> GetInviteeShadowingCompleteDataList = new ArrayList<>();
        List<Long> idList = new ArrayList<>();
        List<AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9> InviteSoundRewardList = new ArrayList<>();
        Map<Long, List<AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9>> InviteSoundRewardMapList = new HashMap<>();
        List<AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9> tempList = new ArrayList<>();
        String read = "";
        String unread = "";
        List<AnonymousStructure_59EC12BC2252C231E768B533AE72CDF6> userReadNumList = new ArrayList<>();
        Long allNum = 0L;
        Long readNum = 0L;
        Long taskId = 0L;
        GetInviteeShadowingCompleteReturnStructure result = new GetInviteeShadowingCompleteReturnStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getInviteeShadowingComplete---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，userId:")).append(Buildins.function().toString(userId)).toString()));
        if ((Buildins.function().equals(userId, GlobalContext.getSessionVariable().currentUser.userId))) {
        } else {
            result.code = "-1"; 
            result.msg = "非当前用户，非法请求！"; 

            return result;
        } 

        list = getInviteeShadowingCompleteCustomizeServiceMapper.getAnonymousStructure_55EC0DD15733B10FBBC540DC36B44C21(userId); 
        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            taskId = Buildins.function().get(list, 0L).inviterRecord.taskId; 
        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getInviteeShadowingComplete---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，list:")).append(Buildins.function().toString(list)).toString()));
        for (Long index = 0L; index < list.size(); index++) {
            AnonymousStructure_55EC0DD15733B10FBBC540DC36B44C21 item = list.get(index.intValue());
            Buildins.function().add(idList, item.inviterRecord.id);
        } 

        InviteSoundRewardList = getInviteeShadowingCompleteCustomizeServiceMapper.getAnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9(idList, taskId); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getInviteeShadowingComplete---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，InviteSoundRewardList:")).append(Buildins.function().toString(InviteSoundRewardList)).toString()));
        InviteSoundRewardMapList = Buildins.function().listGroupBy(InviteSoundRewardList, (item) -> item.inviteSoundReward.id); 
        for (Long index = 0L; index < list.size(); index++) {
            AnonymousStructure_55EC0DD15733B10FBBC540DC36B44C21 item = list.get(index.intValue());
            GetInviteeShadowingCompleteData = Buildins.function().newWithInitiation(new GetInviteeShadowingCompleteDataStructure(), _bean1 -> {}); 
            tempList = Buildins.function().mapGet(InviteSoundRewardMapList, item.inviterRecord.id); 
            if (Buildins.function().hasValue(tempList)) {
                for (Long index1 = 0L; index1 < tempList.size(); index1++) {
                    AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9 item1 = tempList.get(index1.intValue());
                    GetInviteeShadowingCompleteData.currentUserClaimItems = "0"; 
                    GetInviteeShadowingCompleteData.inviteeMaterialConfigId = item1.inviteSoundReward.materialConfigId; 

                    if (((Buildins.function().equals(item1.inviteSoundReward.materialConfigId, item.inviterRecord.phaseTwoId)) && ((Buildins.function().equals(item1.inviteSoundReward.receiveStatus, ReceiveStatusEnum.FIELD_0)) || (Buildins.function().equals(item1.inviteSoundReward.receiveStatus, ReceiveStatusEnum.FIELD_5))))) {
                        GetInviteeShadowingCompleteData.currentUserClaimItems = "1"; 
                        GetInviteeShadowingCompleteData.inviteeMaterialConfigId = item1.inviteSoundReward.materialConfigId; 

                        break; 
                    } else {
                    } 

                    if (((Buildins.function().equals(item1.inviteSoundReward.materialConfigId, item.inviterRecord.phaseThreeId)) && ((Buildins.function().equals(item1.inviteSoundReward.receiveStatus, ReceiveStatusEnum.FIELD_0)) || (Buildins.function().equals(item1.inviteSoundReward.receiveStatus, ReceiveStatusEnum.FIELD_5))))) {
                        GetInviteeShadowingCompleteData.currentUserClaimItems = "2"; 
                        GetInviteeShadowingCompleteData.inviteeMaterialConfigId = item1.inviteSoundReward.materialConfigId; 

                        break; 
                    } else {
                        GetInviteeShadowingCompleteData.currentUserClaimItems = "3"; 
                        GetInviteeShadowingCompleteData.inviteeMaterialConfigId = item1.inviteSoundReward.materialConfigId; 

                    } 

                } 

            } else {
            } 

            Buildins.function().add(idList, item.inviterRecord.id);
{
                String _it0 = GetInviteeShadowingCompleteData.currentUserClaimItems;
                if (Buildins.function().equals(_it0, "3")) {
                    GetInviteeShadowingCompleteData.rewardStatus = "3"; 
                } else if (Buildins.function().equals(_it0, "0")) {
                    GetInviteeShadowingCompleteData.rewardStatus = "1"; 
                } else {
                    GetInviteeShadowingCompleteData.rewardStatus = "2"; 
                } 

            } 
            GetInviteeShadowingCompleteData.read = read; 
            GetInviteeShadowingCompleteData.unread = unread; 
            GetInviteeShadowingCompleteData.userId = item.inviterRecord.inviteeUserId; 
            GetInviteeShadowingCompleteData.taskId = item.inviteSoundReward.raTaskId; 
            GetInviteeShadowingCompleteData.materialConfigId = item.inviteSoundReward.raMaterialConfigId; 
            GetInviteeShadowingCompleteData.name = item.lCAPUser.densePhone; 
            GetInviteeShadowingCompleteData.amount = item.inviteSoundReward.amount; 

            userReadNumList = getInviteeShadowingCompleteCustomizeServiceMapper.getSql1(GetInviteeShadowingCompleteData); 
            for (Long index1 = 0L; index1 < userReadNumList.size(); index1++) {
                AnonymousStructure_59EC12BC2252C231E768B533AE72CDF6 item1 = userReadNumList.get(index1.intValue());
                allNum = (allNum + item1.bNum); 
                readNum = (readNum + item1.readNum); 
                if ((Buildins.function().equals(GetInviteeShadowingCompleteData.inviteeMaterialConfigId, new StringBuilder().append(Buildins.function().toString(item1.materialConfigId)).toString()))) {
                    break; 
                } else {
                } 

            } 

            GetInviteeShadowingCompleteData.inviteeReadNum = readNum; 
            GetInviteeShadowingCompleteData.read = new StringBuilder().append(Buildins.function().toString("已跟读")).append(Buildins.function().toString(readNum)).append(Buildins.function().toString("句")).toString(); 
            GetInviteeShadowingCompleteData.unread = new StringBuilder().append(Buildins.function().toString("再跟读句")).append(Buildins.function().toString((allNum - readNum))).append(Buildins.function().toString("可以解锁")).toString(); 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getInviteeShadowingComplete---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，userReadNumList:")).append(Buildins.function().toString(userReadNumList)).append(Buildins.function().toString("，GetInviteeShadowingCompleteData：")).append(Buildins.function().toString(GetInviteeShadowingCompleteData)).toString()));
            Buildins.function().add(GetInviteeShadowingCompleteDataList, Buildins.function().clone(GetInviteeShadowingCompleteData));
        } 

        result.code = "1"; 
        result.msg = "成功"; 
        result.getInviteeShadowingCompleteData = GetInviteeShadowingCompleteDataList; 

        return result;
    } 

}
