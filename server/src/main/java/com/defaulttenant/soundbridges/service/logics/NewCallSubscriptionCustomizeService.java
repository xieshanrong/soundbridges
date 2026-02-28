package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfNewCallTokenStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfNewCallsubscriptionStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.NewCallsubscriptOriginalDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.NewCallsubscriptionBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.SignService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.netease.codewave.nasl.java.definition.error.InterfaceError; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class NewCallSubscriptionCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NewCallTokenCustomizeService newCallTokenCustomizeService;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private TimestampService timestampService;

    @Autowired
    private SignService signService;

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfNewCallsubscriptionStructure newCallSubscription(String ph) {
        ApiReturnOfNewCallTokenStructure tokenRes = new ApiReturnOfNewCallTokenStructure();
        String token = "";
        LambdaParamWrapper<String> apid = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> appid = new LambdaParamWrapper<>("");
        String appkey = "";
        LambdaParamWrapper<String> traceId = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> timestr = new LambdaParamWrapper<>("");
        String sign = "";
        LambdaParamWrapper<NewCallsubscriptionBodyStructure> body = new LambdaParamWrapper<>(new NewCallsubscriptionBodyStructure());
        NewCallsubscriptOriginalDataStructure originalData = new NewCallsubscriptOriginalDataStructure();
        String originalStr = "";
        Object rsp = new Object();
        String decPh = "";
        ApiReturnOfNewCallsubscriptionStructure result = new ApiReturnOfNewCallsubscriptionStructure();
        tokenRes = newCallTokenCustomizeService.newCallToken(); 
        decPh = aesDecService.aesDec(ph); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("手机号为：")).append(Buildins.function().toString(decPh)).toString()));
        if (Buildins.function().hasValue(tokenRes.rspData.data.access_token)) {
            apid.param = naslConfigurationComponent.getCustomConfig("newCallApId"); 
            appid.param = naslConfigurationComponent.getCustomConfig("newCallAppId"); 
            appkey = naslConfigurationComponent.getCustomConfig("newCallAppKey"); 
            token = tokenRes.rspData.data.access_token; 
            traceId.param = getTraIdService.getTraId(); 
            timestr.param = timestampService.timestamp(); 
            originalData.number = new StringBuilder().append(Buildins.function().toString("86")).append(Buildins.function().toString(decPh)).toString(); 
            originalData.token = token; 

            originalStr = JacksonUtils.toJson(originalData); 
            sign = signService.sign(traceId.param, timestr.param, originalStr, appid.param, appkey); 
            body.param.sign = sign; 
            body.param.originalData = originalData; 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("手机号为：")).append(Buildins.function().toString(ph)).append(Buildins.function().toString("，traceid为：")).append(Buildins.function().toString(traceId.param)).append(Buildins.function().toString("，订阅入参：")).append(Buildins.function().toString(JacksonUtils.toJson(body.param))).toString()));
            rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfNewCallsubscriptionStructure>().setUrl(appAddr.getAddr().getOrDefault("AtomicCapabilities", "") + "/api/exec/newCall").setOpenSsl(appAddr.getAddr().get("AtomicCapabilities-OpenSSL")).addHeader("traceId", traceId.param).addHeader("timestamp", timestr.param).addHeader("apId", apid.param).addHeader("appId", appid.param).addHeader("apiCode", "/subscription/users/sign").addHeader("apiVersion", "1").setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfNewCallsubscriptionStructure.class)).getResult(), true, null); 
{
                Object _it0 = rsp;
                if (_it0 instanceof InterfaceError) {
                    result = JacksonUtils.fromJson(((InterfaceError) rsp).responseBody, ApiReturnOfNewCallsubscriptionStructure.class); 
                } else if (_it0 instanceof ApiReturnOfNewCallsubscriptionStructure) {
                    result = (ApiReturnOfNewCallsubscriptionStructure) rsp; 
                } else {
                } 

            } 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("手机号为：")).append(Buildins.function().toString(ph)).append(Buildins.function().toString("，订阅结果：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        } else {
        } 

        return result;
    } 

}
