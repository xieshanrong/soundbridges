package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.AddBlankAccessTokenRspDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfMsgServiceAddBlankStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.MsgServiceAddBlankBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.MsgServiceAddBlankOriginalDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.MsgServiceAddBlankReqDataStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.SignService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class AddBlankTemplateMiddleCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetAccessTokenMiddleCustomizeService getAccessTokenMiddleCustomizeService;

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

    public ApiReturnOfMsgServiceAddBlankStructure addBlankTemplateMiddle() {
        String appid = "";
        String apid = "";
        String appkey = "";
        String traceId = "";
        String timeStr = "";
        MsgServiceAddBlankBodyStructure addBody = new MsgServiceAddBlankBodyStructure();
        MsgServiceAddBlankOriginalDataStructure addOriginalData = new MsgServiceAddBlankOriginalDataStructure();
        MsgServiceAddBlankReqDataStructure reqData = new MsgServiceAddBlankReqDataStructure();
        String token = "";
        AddBlankAccessTokenRspDataStructure tokenRsp = new AddBlankAccessTokenRspDataStructure();
        String serverRoot = "";
        String chatbotURI = "";
        String str = "";
        String sign = "";
        ApiReturnOfMsgServiceAddBlankStructure result = new ApiReturnOfMsgServiceAddBlankStructure();
        tokenRsp = getAccessTokenMiddleCustomizeService.getAccessTokenMiddle(); 
        if (Buildins.function().hasValue(tokenRsp.data.access_token)) {
            token = tokenRsp.data.access_token; 
            appid = naslConfigurationComponent.getCustomConfig("middleNumMsgAppId"); 
            apid = naslConfigurationComponent.getCustomConfig("middleNumMsgApId"); 
            appkey = naslConfigurationComponent.getCustomConfig("middleNumMsgAppKey"); 
            serverRoot = naslConfigurationComponent.getCustomConfig("messageServerRoot"); 
            chatbotURI = naslConfigurationComponent.getCustomConfig("middleMsgChatbotURI"); 
            traceId = getTraIdService.getTraId(); 
            timeStr = timestampService.timestamp(); 
            reqData.templateName = "中移无障碍应用的模板"; 
            reqData.description = "中移无障碍应用的5g消息模板"; 
            reqData.submit = true; 

            addOriginalData.authorization = new StringBuilder().append(Buildins.function().toString("Bearer ")).append(Buildins.function().toString(token)).toString(); 
            addOriginalData.reqData = reqData; 
            addOriginalData.serverRoot = serverRoot; 
            addOriginalData.chatbotURI = chatbotURI; 

            str = JacksonUtils.toJson(addOriginalData); 
            sign = signService.sign(traceId, timeStr, str, appid, appkey); 
            addBody.originalData = addOriginalData; 
            addBody.sign = sign; 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("5g消息创建空白模板，入参：traceId为：")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString("，body为：")).append(Buildins.function().toString(JacksonUtils.toJson(addBody))).toString()));
            result = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfMsgServiceAddBlankStructure>().setUrl(appAddr.getAddr().getOrDefault("AtomicCapabilities", "") + "/api/exec/msg/service").setOpenSsl(appAddr.getAddr().get("AtomicCapabilities-OpenSSL")).addHeader("traceId", traceId).addHeader("timestamp", timeStr).addHeader("apId", apid).addHeader("appId", appid).addHeader("apiCode", "add-blank-template").addHeader("apiVersion", "1").setBody(addBody).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfMsgServiceAddBlankStructure.class)).getResult(); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("5g消息创建空白模板，返回：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        } else {
        } 

        return result;
    } 

}
