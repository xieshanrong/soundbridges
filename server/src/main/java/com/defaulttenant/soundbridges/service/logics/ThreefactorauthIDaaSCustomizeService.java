package com.defaulttenant.soundbridges.service.logics; 

import com.cola.backendTracking.api.LogApi; 
import com.cola.backendTracking.model.LogParam; 
import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.BackendLogParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.IDaasParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.IDaaS.ApiReturnOfGetThreeCertificatePersonStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.IDaaS.GetThreeCertificatePersonBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.AesDecFrontService; 
import com.defaulttenant.soundbridges.javalogic.EncodeAes5GService; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.Sign5gService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.interceptor.annotation.HttpResponseAround; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.auth.util.http.HttpRequestHandler; 
import java.util.HashMap; 
import java.util.Map; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class ThreefactorauthIDaaSCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private EncodeAes5GService encodeAes5GService;

    @Autowired
    private AesDecFrontService aesDecFrontService;

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private TimestampService timestampService;

    @Autowired
    private Sign5gService sign5gService;

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private LogApi logApi;

    @HttpResponseAround
    public ApiReturnOfGetThreeCertificatePersonStructure threefactorauthIDaaS(IDaasParamStructure userData) {
        String apid = "";
        String appid = "";
        String appkey = "";
        String traceId = "";
        String timestr = "";
        String sign = "";
        GetThreeCertificatePersonBodyStructure body = new GetThreeCertificatePersonBodyStructure();
        Map<String, String> reqData = new HashMap<>();
        String reqStr = "";
        String userName = "";
        String userPhone = "";
        String userIdNumber = "";
        String encryptNonce = "";
        String reqTime = "";
        BackendLogParamStructure backendLogParam = new BackendLogParamStructure();
        LogParam logParam = new LogParam();
        ApiReturnOfGetThreeCertificatePersonStructure result = new ApiReturnOfGetThreeCertificatePersonStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用threefactorauthIDaaS入参：")).append(Buildins.function().toString(userData)).toString()));
        if (Buildins.function().hasValue(userData.userName, userData.userPhone, userData.userIdNumber)) {
            appkey = naslConfigurationComponent.getCustomConfig("IDassAppKey"); 
            userName = encodeAes5GService.encodeAes5G(aesDecFrontService.aesDecFront(userData.userName), appkey); 
            userPhone = encodeAes5GService.encodeAes5G(aesDecFrontService.aesDecFront(userData.userPhone), appkey); 
            userIdNumber = aesDecFrontService.aesDecFront(userData.userIdNumber); 
            if ((Buildins.function().length(userIdNumber).compareTo(18L) > 0)) {
                userIdNumber = Buildins.function().subString(userIdNumber, 0L, 18L); 
            } else {
            } 

            userIdNumber = encodeAes5GService.encodeAes5G(userIdNumber, appkey); 
            appid = naslConfigurationComponent.getCustomConfig("IDaaSAppId"); 
            traceId = getTraIdService.getTraId(); 
            timestr = timestampService.timestamp(); 
            encryptNonce = encodeAes5GService.encodeAes5G(traceId, appkey); 
            sign = sign5gService.sign5g(traceId, encryptNonce, userPhone, appkey, userName, userIdNumber); 
            Buildins.function().mapPut(reqData, "nonce", traceId);
            Buildins.function().mapPut(reqData, "encryptNonce", encryptNonce);
            Buildins.function().mapPut(reqData, "name", userName);
            Buildins.function().mapPut(reqData, "phoneNo", userPhone);
            Buildins.function().mapPut(reqData, "identifyCardNO", userIdNumber);
            reqStr = JacksonUtils.toJson(reqData); 
            body.req = reqStr; 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用threefactorauthIDaaS接口入参：nonce：")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString("，timestamp：")).append(Buildins.function().toString(timestr)).append(Buildins.function().toString("，apid：")).append(Buildins.function().toString(apid)).append(Buildins.function().toString("，appId：")).append(Buildins.function().toString(appid)).append(Buildins.function().toString("，signValue：")).append(Buildins.function().toString(sign)).append(Buildins.function().toString(",body：")).append(Buildins.function().toString(body)).toString()));
            reqTime = timestampService.timestamp(); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("个人实名认证三要素接口时间戳：")).append(Buildins.function().toString(reqTime)).toString()));
            result = ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfGetThreeCertificatePersonStructure>().setUrl(appAddr.getAddr().getOrDefault("IDaaS", "") + "/platform_v1/credibleAuth/certificatePerson.do").setOpenSsl(appAddr.getAddr().get("IDaaS-OpenSSL")).addHeader("appId", appid).addHeader("signValue", sign).addHeader("Content-Type", "application/x-www-form-urlencoded").setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfGetThreeCertificatePersonStructure.class)).getResult(); 
            LCAP_LOGGER.info(Buildins.function().toString("个人实名认证三要素接口：埋点开始------------------------------"));
            backendLogParam.logTime = Buildins.function().fromString(timestampService.timestamp(), Long.class); 
            backendLogParam.reqMethod = GlobalContext.getSessionVariable().httpRequest.requestMethod; 
            backendLogParam.reqPath = "/api/lcplogics/threefactorauthIDaaS"; 
            backendLogParam.url = GlobalContext.getSessionVariable().httpRequest.requestURL; 
            backendLogParam.traceId = HttpRequestHandler.getCookie("authorization").value; 
            backendLogParam.responseTime = (Buildins.function().fromString(timestampService.timestamp(), Long.class) - Buildins.function().fromString(reqTime, Long.class)); 
            backendLogParam.statusCode = GlobalContext.getSessionVariable().httpResponse.status; 
            backendLogParam.serviceName = "认证服务"; 
            backendLogParam.errorCode = Buildins.function().toString(result.code); 
            backendLogParam.userUniqueId = userPhone; 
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
            logParam.event = "IDaas"; 
            logParam.eventName = "实名认证"; 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("个人实名认证三要素接口：埋点参数logParam是--")).append(Buildins.function().toString(logParam)).toString()));
            logApi.log(logParam);
            LCAP_LOGGER.info(Buildins.function().toString("个人实名认证三要素接口：埋点结束------------------------------"));
        } else {
            result.code = "1"; 
            result.desc = "必要参数不能为空"; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用threefactorauthIDaaS回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
