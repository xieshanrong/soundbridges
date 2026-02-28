package com.defaulttenant.soundbridges.service.logics; 

import callRelated.controller.MessageApi; 
import com.cola.backendTracking.api.LogApi; 
import com.cola.backendTracking.model.LogParam; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SmsVerificationEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.SendStatusEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.VerifyStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.BackendLogParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9380A93654C063943CCD6F0C0A509392; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.GnerateCodeService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.repository.SendLogOutMesCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SmsVerificationEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.interceptor.annotation.HttpResponseAround; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.auth.util.http.HttpRequestHandler; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class SendLogOutMesCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SendLogOutMesCustomizeServiceMapper sendLogOutMesCustomizeServiceMapper;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private GnerateCodeService gnerateCodeService;

    @Autowired
    private TimestampService timestampService;

    @Autowired
    private MessageApi messageApi;

    @Autowired
    private LogApi logApi;

    @Autowired
    private SmsVerificationEntityService smsVerificationEntityService;

    @HttpResponseAround
    public StandardReturnStructure sendLogOutMes() {
        LambdaParamWrapper<String> code = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> userid = new LambdaParamWrapper<>("");
        String decPh = "";
        List<AnonymousStructure_9380A93654C063943CCD6F0C0A509392> userList = new ArrayList<>();
        AnonymousStructure_9380A93654C063943CCD6F0C0A509392 head = new AnonymousStructure_9380A93654C063943CCD6F0C0A509392();
        SmsVerificationEntity po = new SmsVerificationEntity();
        LambdaParamWrapper<ZonedDateTime> nowTime = new LambdaParamWrapper<>(ZonedDateTime.now());
        List<Long> numList = new ArrayList<>();
        String reqTime = "";
        BackendLogParamStructure backendLogParam = new BackendLogParamStructure();
        LogParam logParam = new LogParam();
        StandardReturnStructure result = new StandardReturnStructure();
        userid.param = GlobalContext.getSessionVariable().currentUser.userId; 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("注销验证码：用户为：")).append(Buildins.function().toString(userid.param)).toString()));
        numList = sendLogOutMesCustomizeServiceMapper.getSql1(userid.param); 
        if ((Buildins.function().length(numList).compareTo(0L) > 0)) {
            result.code = "1"; 
            result.msg = "短信下发频繁"; 

        } else {
            userList = sendLogOutMesCustomizeServiceMapper.getAnonymousStructure_9380A93654C063943CCD6F0C0A509392(userid.param); 
            if ((Buildins.function().length(userList).compareTo(0L) > 0)) {
                head = Buildins.function().listHead(userList); 
                decPh = aesDecService.aesDec(head.lCAPUser.phone); 
                code.param = gnerateCodeService.generateCode(); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("注销验证码：用户为：")).append(Buildins.function().toString(userid.param)).append(Buildins.function().toString("，手机号为：：")).append(Buildins.function().toString(decPh)).append(Buildins.function().toString("，验证码为：")).append(Buildins.function().toString(code.param)).toString()));
                reqTime = timestampService.timestamp(); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("注销验证码并发送接口时间戳：")).append(Buildins.function().toString(reqTime)).toString()));
                messageApi.sendBlankMessage(new StringBuilder().append(Buildins.function().toString("【中移互联】[中移无障碍]验证码：")).append(Buildins.function().toString(code.param)).append(Buildins.function().toString("。您正在进行身份验证，需要进行验证码校验(10分钟内有效)，请勿向任何人提供此验证码。【中国移动 中移无障碍】")).toString(), new StringBuilder().append(Buildins.function().toString("86")).append(Buildins.function().toString(decPh)).toString(), "middleNum", true);
                LCAP_LOGGER.info(Buildins.function().toString("注销验证码并发送接口：埋点开始------------------------------"));
                backendLogParam.logTime = Buildins.function().fromString(timestampService.timestamp(), Long.class); 
                backendLogParam.reqMethod = GlobalContext.getSessionVariable().httpRequest.requestMethod; 
                backendLogParam.reqPath = "/api/lcplogics/sendLogOutMes"; 
                backendLogParam.url = GlobalContext.getSessionVariable().httpRequest.requestURL; 
                backendLogParam.traceId = HttpRequestHandler.getCookie("authorization").value; 
                backendLogParam.responseTime = (Buildins.function().fromString(timestampService.timestamp(), Long.class) - Buildins.function().fromString(reqTime, Long.class)); 
                backendLogParam.statusCode = GlobalContext.getSessionVariable().httpResponse.status; 
                backendLogParam.serviceName = "短信验证码服务"; 
                backendLogParam.errorCode = "0"; 
                backendLogParam.userUniqueId = decPh; 
                backendLogParam.clientIp = GlobalContext.getSessionVariable().httpRequest.remoteIp; 
                backendLogParam.eventDataStr = GlobalContext.getSessionVariable().httpRequest.body; 

                logParam.reqMethod = backendLogParam.reqMethod; 
                logParam.reqPath = backendLogParam.reqPath; 
                logParam.url = backendLogParam.url; 
                logParam.protocol = backendLogParam.protocol; 
                logParam.traceId = backendLogParam.traceId; 
                logParam.statusCode = LogicCallUtils.toDependenceType((backendLogParam.statusCode)); 

                logParam.serviceName = backendLogParam.serviceName; 
                logParam.errorCode = backendLogParam.errorCode; 
                logParam.userUniqueId = backendLogParam.userUniqueId; 
                logParam.userUniqueIdType = backendLogParam.userUniqueIdType; 
                logParam.eventDataStr = backendLogParam.eventDataStr; 
                logParam.responseTime = backendLogParam.responseTime; 
                logParam.clientIp = backendLogParam.clientIp; 
                logParam.event = "sendMes"; 
                logParam.eventName = "发送验证码"; 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("注销验证码并发送接口：埋点参数logParam是--")).append(Buildins.function().toString(logParam)).toString()));
                logApi.log(logParam);
                LCAP_LOGGER.info(Buildins.function().toString("注销验证码并发送接口：埋点结束------------------------------"));
                nowTime.param = Buildins.function().currDateTime("global"); 
                po = Buildins.function().newWithInitiation(new SmsVerificationEntity(), _bean1 -> {
    _bean1.code = code.param; 
    _bean1.userId = userid.param; 
    _bean1.status = VerifyStatusEnum.FIELD_0; 
    _bean1.sendStatus = SendStatusEnum.FIELD_1; 
    _bean1.expireTime = Buildins.function().alterDateTime(nowTime.param, "Increase", 10L, "minute"); 
    _bean1.sendTime = nowTime.param; 
    _bean1.type = "5g"; 
} ); 
                smsVerificationEntityService.create(po);
                result.code = "0"; 
                result.msg = "成功"; 

            } else {
                result.code = "1"; 
                result.msg = "手机号不存在"; 

            } 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("注销验证码：用户为：")).append(Buildins.function().toString(userid.param)).append(Buildins.function().toString("，最终返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
