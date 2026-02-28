package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfApplyKeyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApplyKeyBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApplyKeyOriginalDataStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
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
public class ApplyKeyCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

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

    public ApiReturnOfApplyKeyStructure applyKey() {
        LambdaParamWrapper<ApplyKeyBodyStructure> body = new LambdaParamWrapper<>(new ApplyKeyBodyStructure());
        ApplyKeyOriginalDataStructure originalData = new ApplyKeyOriginalDataStructure();
        String apkey = "";
        LambdaParamWrapper<String> appid = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> apid = new LambdaParamWrapper<>("");
        String appkey = "";
        LambdaParamWrapper<String> traceId = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> timeStr = new LambdaParamWrapper<>("");
        String bodyStr = "";
        Object rsp = new Object();
        String clientCode = "";
        ApiReturnOfApplyKeyStructure result = new ApiReturnOfApplyKeyStructure();
        apkey = naslConfigurationComponent.getCustomConfig("isTwoApKey"); 
        clientCode = naslConfigurationComponent.getCustomConfig("isTwoClientCode"); 
        appid.param = naslConfigurationComponent.getCustomConfig("isTwoAppId"); 
        apid.param = naslConfigurationComponent.getCustomConfig("isTwoApId"); 
        appkey = naslConfigurationComponent.getCustomConfig("isTwoAppKey"); 
        traceId.param = getTraIdService.getTraId(); 
        timeStr.param = timestampService.timestamp(); 
        originalData.apKey = apkey; 
        originalData.clientCode = clientCode; 

        bodyStr = JacksonUtils.toJson(originalData); 
        body.param.originalData = originalData; 
        body.param.sign = signService.sign(traceId.param, timeStr.param, bodyStr, appid.param, appkey); 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("traceId为：")).append(Buildins.function().toString(traceId.param)).append(Buildins.function().toString("，appid为：")).append(Buildins.function().toString(appid.param)).append(Buildins.function().toString("，二次号令牌申请入参为：")).append(Buildins.function().toString(JacksonUtils.toJson(body.param))).toString()));
        rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfApplyKeyStructure>().setUrl(appAddr.getAddr().getOrDefault("AtomicCapabilities", "") + "/api/exec/two_number").setOpenSsl(appAddr.getAddr().get("AtomicCapabilities-OpenSSL")).addHeader("traceId", traceId.param).addHeader("timestamp", timeStr.param).addHeader("apId", apid.param).addHeader("appId", appid.param).addHeader("apiCode", "applyKey").addHeader("apiVersion", "1").setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfApplyKeyStructure.class)).getResult(), true, null); 
{
            Object _it0 = rsp;
            if (_it0 instanceof ApiReturnOfApplyKeyStructure) {
                result = (ApiReturnOfApplyKeyStructure) rsp; 
            } else if (_it0 instanceof InterfaceError) {
                result.resultCode = "400"; 
                result.desc = ((InterfaceError) rsp).errorMsg; 

            } else {
            } 

        } 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("traceId为：")).append(Buildins.function().toString(traceId.param)).append(Buildins.function().toString("，二次号令牌申请返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
