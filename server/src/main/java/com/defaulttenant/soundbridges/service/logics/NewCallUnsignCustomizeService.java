package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.NewCallUnsignBodyStructure; 
import com.defaulttenant.soundbridges.javalogic.SignService; 
import com.netease.codewave.nasl.java.definition.error.InterfaceError; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import javax.annotation.Resource; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.NewCallsubscriptOriginalDataStructure; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import org.springframework.http.HttpMethod; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfNewCallTokenStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfNewCallUnsignStructure; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 

@Service
public class NewCallUnsignCustomizeService {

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

    public ApiReturnOfNewCallUnsignStructure newCallUnsign(String ph) {
        ApiReturnOfNewCallTokenStructure tokenRes = new ApiReturnOfNewCallTokenStructure();
        String token = "";
        LambdaParamWrapper<String> apid = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> appid = new LambdaParamWrapper<>("");
        String appkey = "";
        LambdaParamWrapper<String> traceId = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> timestr = new LambdaParamWrapper<>("");
        String sign = "";
        LambdaParamWrapper<NewCallUnsignBodyStructure> body = new LambdaParamWrapper<>(new NewCallUnsignBodyStructure());
        NewCallsubscriptOriginalDataStructure originalData = new NewCallsubscriptOriginalDataStructure();
        String originalStr = "";
        Object rsp = new Object();
        String decPh = "";
        ApiReturnOfNewCallUnsignStructure result = new ApiReturnOfNewCallUnsignStructure();
        tokenRes = newCallTokenCustomizeService.newCallToken(); 
        decPh = aesDecService.aesDec(ph); 
        if (CommonFunctionUtil.hasValue(tokenRes.rspData.data.access_token)) {
            apid.param = naslConfigurationComponent.getCustomConfig("newCallApId"); 
            appid.param = naslConfigurationComponent.getCustomConfig("newCallAppId"); 
            appkey = naslConfigurationComponent.getCustomConfig("newCallAppKey"); 
            token = tokenRes.rspData.data.access_token; 
            traceId.param = getTraIdService.getTraId(); 
            timestr.param = timestampService.timestamp(); 
            originalData.number = new StringBuilder().append(CommonFunctionUtil.toString("86")).append(CommonFunctionUtil.toString(decPh)).toString(); 
            originalData.token = token; 

            originalStr = JacksonUtils.toJson(originalData); 
            sign = signService.sign(traceId.param, timestr.param, originalStr, appid.param, appkey); 
            body.param.sign = sign; 
            body.param.originalData = originalData; 

            rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfNewCallUnsignStructure>().setUrl(appAddr.getAddr().getOrDefault("AtomicCapabilities", "") + "/api/exec/newCall").setOpenSsl(appAddr.getAddr().get("AtomicCapabilities-OpenSSL")).addHeader("traceId", traceId.param).addHeader("timestamp", timestr.param).addHeader("apId", apid.param).addHeader("appId", appid.param).addHeader("apiCode", "/subscription/user/unsign").addHeader("apiVersion", "1").setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfNewCallUnsignStructure.class)).getResult(), true, null); 
{
                Object _it0 = rsp;
                if (_it0 instanceof InterfaceError) {
                    result = JacksonUtils.fromJson(((InterfaceError) rsp).responseBody, ApiReturnOfNewCallUnsignStructure.class); 
                } else if (_it0 instanceof ApiReturnOfNewCallUnsignStructure) {
                    result = (ApiReturnOfNewCallUnsignStructure) rsp; 
                } else {
                } 

            } 
            LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("手机号为：")).append(CommonFunctionUtil.toString(ph)).append(CommonFunctionUtil.toString("，取消订阅结果：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(result))).toString()));
        } else {
        } 

        return result;
    } 

}
