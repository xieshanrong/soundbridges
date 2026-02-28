package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.InviteSoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ReceiveStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_257FED849F2308B2CC1303D0389F8F1B; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3; 
import com.defaulttenant.soundbridges.repository.GetInviterTakeEffectCustomizeServiceMapper; 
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
public class GetInviterTakeEffectCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetInviterTakeEffectCustomizeServiceMapper getInviterTakeEffectCustomizeServiceMapper;

    public Map<String, String> getInviterTakeEffect(String userId) {
        List<AnonymousStructure_257FED849F2308B2CC1303D0389F8F1B> list = new ArrayList<>();
        Long issue = 0L;
        Long notIssued = 0L;
        Long totalNum = 0L;
        Long amount = 0L;
        List<AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3> variable1 = new ArrayList<>();
        InviteSoundRewardEntity InviteSoundReward = new InviteSoundRewardEntity();
        Map<String, String> result = new HashMap<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getInviterTakeEffect---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，userId:")).append(Buildins.function().toString(userId)).toString()));
        if ((Buildins.function().equals(userId, GlobalContext.getSessionVariable().currentUser.userId))) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "非当前用户，非法请求！");
            return result;
        } 

        list = getInviterTakeEffectCustomizeServiceMapper.getAnonymousStructure_257FED849F2308B2CC1303D0389F8F1B(userId); 
        variable1 = getInviterTakeEffectCustomizeServiceMapper.getAnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getInviterTakeEffect---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，list:")).append(Buildins.function().toString(list)).toString()));
        if (Buildins.function().hasValue(list)) {
            for (Long index = 0L; index < list.size(); index++) {
                AnonymousStructure_257FED849F2308B2CC1303D0389F8F1B item = list.get(index.intValue());
                if (((Buildins.function().equals(item.inviteSoundReward.receiveStatus, ReceiveStatusEnum.FIELD_0)) || (Buildins.function().equals(item.inviteSoundReward.receiveStatus, ReceiveStatusEnum.FIELD_5)))) {
                    notIssued = (notIssued + 1L); 
                    InviteSoundReward = item.inviteSoundReward; 
                } else {
                    issue = (issue + 1L); 
                } 

            } 

            Buildins.function().mapPut(result, "totalNum", new StringBuilder().append(Buildins.function().toString(Buildins.function().length(list))).toString());
            if (Buildins.function().hasValue(Buildins.function().get(list, 0L).inviteSoundReward)) {
                amount = Buildins.function().get(list, 0L).inviteSoundReward.amount; 
            } else {
                amount = 0L; 
            } 

            Buildins.function().mapPut(result, "amount", new StringBuilder().append(Buildins.function().toString(amount)).toString());
            Buildins.function().mapPut(result, "issue", new StringBuilder().append(Buildins.function().toString(issue)).toString());
            Buildins.function().mapPut(result, "notIssued", new StringBuilder().append(Buildins.function().toString(notIssued)).toString());
            Buildins.function().mapPut(result, "taskId", new StringBuilder().append(Buildins.function().toString(InviteSoundReward.raTaskId)).toString());
            Buildins.function().mapPut(result, "materialConfigId", new StringBuilder().append(Buildins.function().toString(InviteSoundReward.raMaterialConfigId)).toString());
        } else {
            Buildins.function().mapPut(result, "amount", "0");
            Buildins.function().mapPut(result, "issue", "0");
            Buildins.function().mapPut(result, "notIssued", "0");
        } 

        Buildins.function().mapPut(result, "code", "1");
        Buildins.function().mapPut(result, "msg", "成功");
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getInviterTakeEffect---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
