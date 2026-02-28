package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.AddBlankAccessTokenRspDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfMsgServiceGetAccessTokenStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.MsgServiceGetAccessTokenBodyStructure; 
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
import java.util.HashMap; 
import java.util.Map; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class GetAccessTokenMiddleCustomizeService {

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

    public AddBlankAccessTokenRspDataStructure getAccessTokenMiddle() {
        LambdaParamWrapper<MsgServiceGetAccessTokenBodyStructure> tokenBody = new LambdaParamWrapper<>(new MsgServiceGetAccessTokenBodyStructure());
        String tokenBodyStr = "";
        Map<String, String> map = new HashMap<>();
        String tokenSign = "";
        LambdaParamWrapper<String> traceId = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> timeStr = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> appid = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> apid = new LambdaParamWrapper<>("");
        String appkey = "";
        Object rsp = new Object();
        AddBlankAccessTokenRspDataStructure result = new AddBlankAccessTokenRspDataStructure();
        appid.param = naslConfigurationComponent.getCustomConfig("middleNumMsgAppId"); 
        apid.param = naslConfigurationComponent.getCustomConfig("middleNumMsgApId"); 
        appkey = naslConfigurationComponent.getCustomConfig("middleNumMsgAppKey"); 
        tokenBodyStr = JacksonUtils.toJson(map); 
        traceId.param = getTraIdService.getTraId(); 
        timeStr.param = timestampService.timestamp(); 
        tokenSign = signService.sign(traceId.param, timeStr.param, tokenBodyStr, appid.param, appkey); 
        tokenBody.param.sign = tokenSign; 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("5g消息获取token，traceid：")).append(Buildins.function().toString(traceId.param)).append(Buildins.function().toString("，aapid:")).append(Buildins.function().toString(appid.param)).append(Buildins.function().toString("，apid：")).append(Buildins.function().toString(apid.param)).append(Buildins.function().toString("，body：")).append(Buildins.function().toString(JacksonUtils.toJson(tokenBody.param))).toString()));
        rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfMsgServiceGetAccessTokenStructure>().setUrl(appAddr.getAddr().getOrDefault("AtomicCapabilities", "") + "/api/exec/msg/service").setOpenSsl(appAddr.getAddr().get("AtomicCapabilities-OpenSSL")).addHeader("traceId", traceId.param).addHeader("timestamp", timeStr.param).addHeader("apId", apid.param).addHeader("appId", appid.param).addHeader("apiCode", "getAccessToken").addHeader("apiVersion", "1").setBody(tokenBody.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfMsgServiceGetAccessTokenStructure.class)).getResult(), true, null); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("5g消息获取token返回：")).append(Buildins.function().toString(rsp)).toString()));
{
            Object _it0 = rsp;
            if (_it0 instanceof ApiReturnOfMsgServiceGetAccessTokenStructure) {
                result = ((ApiReturnOfMsgServiceGetAccessTokenStructure) rsp).rspData; 
            } else if (_it0 instanceof InterfaceError) {
            } else {
            } 

        } 
        return result;
    } 

}
