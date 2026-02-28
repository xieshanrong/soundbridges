package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.AddBlankAccessTokenRspDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfRefreshTemplateStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.AuditTemplateOriginalDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.AuditTemplateReqDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.RefreshTemplateBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.SignService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class RefreshTemplateModdleCustomizeService {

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

    public void refreshTemplateModdle() {
        AddBlankAccessTokenRspDataStructure tokenRsp = new AddBlankAccessTokenRspDataStructure();
        String token = "";
        String appid = "";
        String apid = "";
        String appkey = "";
        String serverRoot = "";
        String chatbotURI = "";
        String traceId = "";
        String timeStr = "";
        RefreshTemplateBodyStructure body = new RefreshTemplateBodyStructure();
        List<String> list = new ArrayList<>();
        AuditTemplateOriginalDataStructure originalData = new AuditTemplateOriginalDataStructure();
        AuditTemplateReqDataStructure reqData = new AuditTemplateReqDataStructure();
        String bodyStr = "";
        String sign = "";
        ApiReturnOfRefreshTemplateStructure rsp = new ApiReturnOfRefreshTemplateStructure();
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
            Buildins.function().add(list, naslConfigurationComponent.getCustomConfig("middleNumStaticTemplateId"));
            Buildins.function().add(list, naslConfigurationComponent.getCustomConfig("middleNumOthStaticTemplateId"));
            Buildins.function().add(list, naslConfigurationComponent.getCustomConfig("middleNumBlankTemplate"));
            reqData.templateIDs = list; 

            originalData.authorization = new StringBuilder().append(Buildins.function().toString("Bearer ")).append(Buildins.function().toString(token)).toString(); 
            originalData.serverRoot = serverRoot; 
            originalData.chatbotURI = chatbotURI; 
            originalData.reqData = reqData; 

            bodyStr = JacksonUtils.toJson(originalData); 
            sign = signService.sign(traceId, timeStr, bodyStr, appid, appkey); 
            body.originalData = originalData; 
            body.sign = sign; 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("5g消息刷新模板，入参：traceid为：")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString("，body为：")).append(Buildins.function().toString(JacksonUtils.toJson(body))).toString()));
            rsp = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfRefreshTemplateStructure>().setUrl(appAddr.getAddr().getOrDefault("AtomicCapabilities", "") + "/api/exec/msg/service").setOpenSsl(appAddr.getAddr().get("AtomicCapabilities-OpenSSL")).addHeader("traceId", traceId).addHeader("timestamp", timeStr).addHeader("apId", apid).addHeader("appId", appid).addHeader("apiCode", "refresh-template").addHeader("apiVersion", "1").setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfRefreshTemplateStructure.class)).getResult(); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("5g消息刷新模板，结果返回：traceid为：")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString("，body为：")).append(Buildins.function().toString(JacksonUtils.toJson(rsp))).toString()));
        } else {
        } 

        return ;
    } 

}
