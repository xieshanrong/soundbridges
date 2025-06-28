package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.javalogic.SignService; 
import com.netease.codewave.nasl.java.definition.error.InterfaceError; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfNewCallsubscriptionStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import javax.annotation.Resource; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.NewCallsubscriptOriginalDataStructure; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import org.springframework.http.HttpMethod; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfNewCallTokenStructure; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import org.slf4j.Logger; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.NewCallsubscriptionBodyStructure; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 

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
        String apid = "";
        String appid = "";
        String appkey = "";
        String traceId = "";
        String timestr = "";
        String sign = "";
        NewCallsubscriptionBodyStructure body = new NewCallsubscriptionBodyStructure();
        NewCallsubscriptOriginalDataStructure originalData = new NewCallsubscriptOriginalDataStructure();
        String originalStr = "";
        Object rsp = new Object();
        String decPh = "";
        ApiReturnOfNewCallsubscriptionStructure result = new ApiReturnOfNewCallsubscriptionStructure();
        tokenRes = newCallTokenCustomizeService.newCallToken(); 
        decPh = aesDecService.aesDec(ph); 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("手机号为：")).append(CommonFunctionUtil.toString(decPh)).toString()));
        if (CommonFunctionUtil.hasValue(tokenRes.rspData.data.access_token)) {
            apid = naslConfigurationComponent.getCustomConfig("newCallApId"); 
            appid = naslConfigurationComponent.getCustomConfig("newCallAppId"); 
            appkey = naslConfigurationComponent.getCustomConfig("newCallAppKey"); 
            token = tokenRes.rspData.data.access_token; 
            traceId = getTraIdService.getTraId(); 
            timestr = timestampService.timestamp(); 
            originalData.number = new StringBuilder().append(CommonFunctionUtil.toString("86")).append(CommonFunctionUtil.toString(decPh)).toString(); 
            originalData.token = token; 

            originalStr = JacksonUtils.toJson(originalData); 
            sign = signService.sign(traceId, timestr, originalStr, appid, appkey); 
            body.sign = sign; 
            body.originalData = originalData; 

            rsp = (ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfNewCallsubscriptionStructure>().setUrl(appAddr.getAddr().getOrDefault("AtomicCapabilities", "") + "/api/exec/newCall").setOpenSsl(appAddr.getAddr().get("AtomicCapabilities-OpenSSL")).addHeader("traceId", traceId).addHeader("timestamp", timestr).addHeader("apId", apid).addHeader("appId", appid).addHeader("apiCode", "/subscription/users/sign").addHeader("apiVersion", "1").setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfNewCallsubscriptionStructure.class)).getResult()); 

{
                Object _it0 = rsp;
                if (_it0 instanceof InterfaceError) {
                    result = JacksonUtils.fromJson(((InterfaceError) rsp).responseBody, ApiReturnOfNewCallsubscriptionStructure.class); 
                } else if (_it0 instanceof ApiReturnOfNewCallsubscriptionStructure) {
                    result = (ApiReturnOfNewCallsubscriptionStructure) rsp; 
                } else {
                } 

            } 
            LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("手机号为：")).append(CommonFunctionUtil.toString(ph)).append(CommonFunctionUtil.toString("，订阅结果：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(result))).toString()));
        } else {
        } 

        return result;
    } 

}
