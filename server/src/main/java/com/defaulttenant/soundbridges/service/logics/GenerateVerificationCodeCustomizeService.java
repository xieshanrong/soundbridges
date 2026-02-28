package com.defaulttenant.soundbridges.service.logics; 

import callRelated.controller.MessageApi; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SmsVerificationEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.SendStatusEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.VerifyStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9380A93654C063943CCD6F0C0A509392; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.GnerateCodeService; 
import com.defaulttenant.soundbridges.repository.GenerateVerificationCodeCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SmsVerificationEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GenerateVerificationCodeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GenerateVerificationCodeCustomizeServiceMapper generateVerificationCodeCustomizeServiceMapper;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private GnerateCodeService gnerateCodeService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private MessageApi messageApi;

    @Autowired
    private SendSmsNewCustomizeService sendSmsNewCustomizeService;

    @Autowired
    private SmsVerificationEntityService smsVerificationEntityService;

    public StandardReturnStructure generateVerificationCode(String materialConfigId) {
        LambdaParamWrapper<String> code = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> userid = new LambdaParamWrapper<>("");
        String decPh = "";
        List<AnonymousStructure_9380A93654C063943CCD6F0C0A509392> userList = new ArrayList<>();
        AnonymousStructure_9380A93654C063943CCD6F0C0A509392 head = new AnonymousStructure_9380A93654C063943CCD6F0C0A509392();
        SmsVerificationEntity po = new SmsVerificationEntity();
        LambdaParamWrapper<ZonedDateTime> nowTime = new LambdaParamWrapper<>(ZonedDateTime.now());
        List<String> goods = new ArrayList<>();
        String goodName = "";
        String smsSendType = "";
        List<Long> numList = new ArrayList<>();
        StandardReturnStructure result = new StandardReturnStructure();
        userid.param = GlobalContext.getSessionVariable().currentUser.userId; 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("生成验证码：用户为：")).append(Buildins.function().toString(userid.param)).append(Buildins.function().toString("，材料配置ID为：")).append(Buildins.function().toString(materialConfigId)).toString()));
        numList = generateVerificationCodeCustomizeServiceMapper.getSql1(userid.param); 
        if ((Buildins.function().length(numList).compareTo(0L) > 0)) {
            result.code = "1"; 
            result.msg = "短信下发频繁"; 

        } else {
            userList = generateVerificationCodeCustomizeServiceMapper.getAnonymousStructure_9380A93654C063943CCD6F0C0A509392(userid.param); 
            if ((Buildins.function().length(userList).compareTo(0L) > 0)) {
                head = Buildins.function().listHead(userList); 
                goods = generateVerificationCodeCustomizeServiceMapper.getSql2(materialConfigId); 
                if ((Buildins.function().length(goods).compareTo(0L) > 0)) {
                    goodName = Buildins.function().listHead(goods); 
                } else {
                } 

                decPh = aesDecService.aesDec(head.lCAPUser.phone); 
                code.param = gnerateCodeService.generateCode(); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("生成验证码：用户为：")).append(Buildins.function().toString(userid.param)).append(Buildins.function().toString("，材料配置ID为：")).append(Buildins.function().toString(materialConfigId)).append(Buildins.function().toString("，手机号为：：")).append(Buildins.function().toString(decPh)).append(Buildins.function().toString("，验证码为：")).append(Buildins.function().toString(code.param)).toString()));
                smsSendType = naslConfigurationComponent.getCustomConfig("smsSendType"); 
                if ((Buildins.function().equals(smsSendType, "5GMes"))) {
                    messageApi.sendBlankMessage(new StringBuilder().append(Buildins.function().toString("【中移互联】动态验证码：")).append(Buildins.function().toString(code.param)).append(Buildins.function().toString("，10分钟内有效。尊敬的用户，您正在通过中国移动互联网自有渠道领取")).append(Buildins.function().toString(goodName)).append(Buildins.function().toString("权益，请及时完成验证领取。本权益不收取任何费用，无固定合约期限，不涉及违约责任。权益生效及失效时间具体以平台显示为准，无需退订，到期自动失效。若非本人操作请勿泄露。任何索取行为均可能涉嫌诈骗。【中国移动 中移无障碍】")).toString(), new StringBuilder().append(Buildins.function().toString("86")).append(Buildins.function().toString(decPh)).toString(), "middleNum", true);
                } else {
                    sendSmsNewCustomizeService.sendSmsNew(code.param, goodName, decPh);
                } 

                nowTime.param = Buildins.function().currDateTime("global"); 
                po = Buildins.function().newWithInitiation(new SmsVerificationEntity(), _bean1 -> {
    _bean1.code = code.param; 
    _bean1.userId = userid.param; 
    _bean1.status = VerifyStatusEnum.FIELD_0; 
    _bean1.sendStatus = SendStatusEnum.FIELD_1; 
    _bean1.expireTime = Buildins.function().alterDateTime(nowTime.param, "Increase", 10L, "minute"); 
    _bean1.sendTime = nowTime.param; 
    _bean1.type = "sms"; 
} ); 
                smsVerificationEntityService.create(po);
                result.code = "0"; 
                result.msg = "成功"; 

            } else {
                result.code = "1"; 
                result.msg = "手机号不存在"; 

            } 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("生成验证码：用户为：")).append(Buildins.function().toString(userid.param)).append(Buildins.function().toString("，材料配置ID为：")).append(Buildins.function().toString(materialConfigId)).append(Buildins.function().toString("，最终返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
