package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfApplyKeyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfIsTwoNumberStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.IsTwoNumberBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.IsTwoNumberOpenDataRequestStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.IsTwoNumberOriginalDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.IsTwoNumberServArgsStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.RegTimeService; 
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
public class IsTwoNumberCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private ApplyKeyCustomizeService applyKeyCustomizeService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private TimestampService timestampService;

    @Autowired
    private RegTimeService regTimeService;

    @Autowired
    private SignService signService;

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfIsTwoNumberStructure isTwoNumber(String ph) {
        LambdaParamWrapper<IsTwoNumberBodyStructure> body = new LambdaParamWrapper<>(new IsTwoNumberBodyStructure());
        IsTwoNumberOriginalDataStructure originalData = new IsTwoNumberOriginalDataStructure();
        IsTwoNumberServArgsStructure servArgs = new IsTwoNumberServArgsStructure();
        IsTwoNumberOpenDataRequestStructure openDataRequset = new IsTwoNumberOpenDataRequestStructure();
        ApiReturnOfApplyKeyStructure keyRsp = new ApiReturnOfApplyKeyStructure();
        LambdaParamWrapper<String> appid = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> apid = new LambdaParamWrapper<>("");
        String appkey = "";
        LambdaParamWrapper<String> traceId = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> timeStr = new LambdaParamWrapper<>("");
        Object rsp = new Object();
        String bodyStr = "";
        ApiReturnOfIsTwoNumberStructure result = new ApiReturnOfIsTwoNumberStructure();
        if ((Buildins.function().equals(ph, "19700253767"))) {
            result = JacksonUtils.fromJson("{\n    \"resultCode\": \"00000\",\n    \"desc\": \"ok\",\n    \"serviceTime\": \"20251118172820105\",\n    \"rspdata\": {\n        \"responseSEQ\": \"2025111817282004700000002001\",\n        \"responseTime\": \"20251118172820047\",\n        \"responseCode\": \"0\",\n        \"requestSEQ\": \"30001630009884c10315-bf6a-4142-ab5d-62198b0d5d6d\",\n        \"apId\": \"724051\",\n        \"appId\": \"300016300098\",\n        \"servCode\": \"BAA11\",\n        \"servResult\": {\n            \"row\": {\n                \"name\": \"Is_two_number\",\n                \"attrList\": {\n                    \"value\": \"3\",\n                    \"isBilling\": \"1\",\n                    \"isValid\": \"0\"\n                }\n            }\n        }\n    }\n}", ApiReturnOfIsTwoNumberStructure.class); 
        } else {
            keyRsp = applyKeyCustomizeService.applyKey(); 
            if ((Buildins.function().equals(keyRsp.resultCode, "00000"))) {
                appid.param = naslConfigurationComponent.getCustomConfig("isTwoAppId"); 
                apid.param = naslConfigurationComponent.getCustomConfig("isTwoApId"); 
                appkey = naslConfigurationComponent.getCustomConfig("isTwoAppKey"); 
                traceId.param = getTraIdService.getTraId(); 
                timeStr.param = timestampService.timestamp(); 
                servArgs.phone = ph; 
                servArgs.authCode = traceId.param; 
                servArgs.regTime = regTimeService.regTime(); 

                openDataRequset.servArgs = servArgs; 

                originalData.clientCode = keyRsp.rspdata.clientCode; 
                originalData.key = keyRsp.rspdata.key; 
                originalData.openDataRequest = openDataRequset; 

                bodyStr = JacksonUtils.toJson(originalData); 
                body.param.originalData = originalData; 
                body.param.sign = signService.sign(traceId.param, timeStr.param, bodyStr, appid.param, appkey); 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("traceId为：")).append(Buildins.function().toString(traceId.param)).append(Buildins.function().toString("，二次号查询入参为：")).append(Buildins.function().toString(JacksonUtils.toJson(body.param))).toString()));
                rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfIsTwoNumberStructure>().setUrl(appAddr.getAddr().getOrDefault("AtomicCapabilities", "") + "/api/exec/two_number").setOpenSsl(appAddr.getAddr().get("AtomicCapabilities-OpenSSL")).addHeader("traceId", traceId.param).addHeader("timestamp", timeStr.param).addHeader("apId", apid.param).addHeader("appId", appid.param).addHeader("apiCode", "is_two_number").addHeader("apiVersion", "1").setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfIsTwoNumberStructure.class)).getResult(), true, null); 
{
                    Object _it0 = rsp;
                    if (_it0 instanceof ApiReturnOfIsTwoNumberStructure) {
                        result = (ApiReturnOfIsTwoNumberStructure) rsp; 
                    } else if (_it0 instanceof InterfaceError) {
                        result.resultCode = "400"; 
                        result.desc = ((InterfaceError) rsp).errorMsg; 

                    } else {
                    } 

                } 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("traceId为：")).append(Buildins.function().toString(traceId.param)).append(Buildins.function().toString("，二次号查询返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
            } else {
            } 

        } 

        return result;
    } 

}
