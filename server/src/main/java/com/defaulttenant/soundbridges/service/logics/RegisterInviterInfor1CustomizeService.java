package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.InviterRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.repository.RegisterInviterInfor1CustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.InviterRecordEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class RegisterInviterInfor1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private RegisterInviterInfor1CustomizeServiceMapper registerInviterInfor1CustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private InviterRecordEntityService inviterRecordEntityService;

    public Map<String, String> registerInviterInfor1(String userId, String code, String inviterUserId) {
        List<AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B> list = new ArrayList<>();
        AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B InvitationCodeRecord = new AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B();
        List<AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3> InviterRecordList = new ArrayList<>();
        List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> LCAPUserList = new ArrayList<>();
        AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C LCAPUser = new AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C();
        List<AnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE> list2 = new ArrayList<>();
        InviterRecordEntity InviterRecord = new InviterRecordEntity();
        Long taskId = 0L;
        List<AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED> RegistrationList = new ArrayList<>();
        ZonedDateTime startTime = ZonedDateTime.now();
        Long taskid2 = 0L;
        Map<String, String> result = new HashMap<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("registerInviterInfor---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，userId:")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，code:")).append(Buildins.function().toString(code)).append(Buildins.function().toString(", inviterUserId:")).append(Buildins.function().toString(inviterUserId)).toString()));
        if ((Buildins.function().equals(userId, GlobalContext.getSessionVariable().currentUser.userId))) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "非当前用户，非法请求！");
            return result;
        } 

        if ((Buildins.function().equals(userId, inviterUserId))) {
            Buildins.function().mapPut(result, "code", "-7");
            Buildins.function().mapPut(result, "msg", "自己邀请自己无效!");
            return result;
        } else {
        } 

        list = registerInviterInfor1CustomizeServiceMapper.getAnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B(inviterUserId, code); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("registerInviterInfor---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，list:")).append(Buildins.function().toString(list)).toString()));
        if ((Buildins.function().hasValue(list) && (Buildins.function().equals(Buildins.function().length(list), 1L)))) {
            InvitationCodeRecord = Buildins.function().get(list, 0L); 
        } else {
            Buildins.function().mapPut(result, "code", "-2");
            Buildins.function().mapPut(result, "msg", "邀请码不存在或者失效！");
            return result;
        } 

        InviterRecordList = registerInviterInfor1CustomizeServiceMapper.getAnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3(userId); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("registerInviterInfor---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，InviterRecordList:")).append(Buildins.function().toString(InviterRecordList)).toString()));
        if (Buildins.function().hasValue(InviterRecordList)) {
            Buildins.function().mapPut(result, "code", "-4");
            Buildins.function().mapPut(result, "msg", "你已受邀分享成功，无法重复受邀！");
            return result;
        } else {
        } 

        LCAPUserList = registerInviterInfor1CustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(userId); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("registerInviterInfor---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，LCAPUserList:")).append(Buildins.function().toString(LCAPUserList)).toString()));
        if ((Buildins.function().hasValue(LCAPUserList) && (Buildins.function().equals(Buildins.function().length(LCAPUserList), 1L)))) {
            LCAPUser = Buildins.function().get(LCAPUserList, 0L); 
        } else {
            Buildins.function().mapPut(result, "code", "-5");
            Buildins.function().mapPut(result, "msg", "用户信息异常！");
            return result;
        } 

        RegistrationList = registerInviterInfor1CustomizeServiceMapper.getAnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED(LCAPUser); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("registerInviterInfor---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，RegistrationList:")).append(Buildins.function().toString(RegistrationList)).toString()));
        if (Buildins.function().hasValue(RegistrationList)) {
            startTime = Buildins.function().get(RegistrationList, 0L).registration.createdTime; 
            if (Buildins.function().hasValue(startTime)) {
            } else {
                startTime = LCAPUser.lCAPUser.createdTime; 
            } 

        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString(Buildins.function().dateDiff(Buildins.function().currDateTime("global"), startTime, "m", true))).toString()));
        if ((Buildins.function().dateDiff(Buildins.function().currDateTime("global"), startTime, "m", true).compareTo(5L) < 0)) {
            Buildins.function().mapPut(result, "code", "-6");
            Buildins.function().mapPut(result, "msg", "你已经存在账号，无法受邀请！");
            return result;
        } else {
        } 

        taskId = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("ActivityOneTaskId"), Long.class); 
        list2 = registerInviterInfor1CustomizeServiceMapper.getAnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE(taskId); 
        if ((Buildins.function().length(list2).compareTo(0L) > 0)) {
            InviterRecord.phaseOneId = new StringBuilder().append(Buildins.function().toString(Buildins.function().get(list2, 0L).soundMaterialConfig.id)).toString(); 
            InviterRecord.taskId = Buildins.function().get(list2, 0L).soundMaterialConfig.taskId; 

        } else {
        } 

        if ((Buildins.function().length(list2).compareTo(1L) > 0)) {
            InviterRecord.phaseTwoId = new StringBuilder().append(Buildins.function().toString(Buildins.function().get(list2, 1L).soundMaterialConfig.id)).toString(); 
        } else {
        } 

        if ((Buildins.function().length(list2).compareTo(2L) > 0)) {
            InviterRecord.phaseThreeId = new StringBuilder().append(Buildins.function().toString(Buildins.function().get(list2, 2L).soundMaterialConfig.id)).toString(); 
        } else {
        } 

        taskid2 = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("ActivityTwoTaskId"), Long.class); 
        InviterRecord.inviterUserId = inviterUserId; 
        InviterRecord.inviteeUserId = userId; 
        InviterRecord.code = code; 
        InviterRecord.isAnthClaim = false; 
        InviterRecord.phaseTaskId = taskid2; 

        inviterRecordEntityService.create(InviterRecord);
        Buildins.function().mapPut(result, "code", "1");
        Buildins.function().mapPut(result, "msg", "成功");
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("registerInviterInfor---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result:")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
