package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.AddBlankAccessTokenRspDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfAuditTemplateStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.AuditTemplateBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.AuditTemplateOriginalDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.AuditTemplateReqDataStructure; 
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
public class AuditTemplateMiddleCustomizeService {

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

    public ApiReturnOfAuditTemplateStructure auditTemplateMiddle(String templateId) {
        AddBlankAccessTokenRspDataStructure tokenRsp = new AddBlankAccessTokenRspDataStructure();
        String token = "";
        String appid = "";
        String apid = "";
        String appkey = "";
        String serverRoot = "";
        String chatbotURI = "";
        String traceId = "";
        String timeStr = "";
        AuditTemplateBodyStructure body = new AuditTemplateBodyStructure();
        AuditTemplateOriginalDataStructure originalData = new AuditTemplateOriginalDataStructure();
        String bodyStr = "";
        List<String> list = new ArrayList<>();
        AuditTemplateReqDataStructure reqData = new AuditTemplateReqDataStructure();
        String sign = "";
        ApiReturnOfAuditTemplateStructure result = new ApiReturnOfAuditTemplateStructure();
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
            Buildins.function().add(list, templateId);
            reqData.templateIDs = list; 

            originalData.authorization = new StringBuilder().append(Buildins.function().toString("Bearer ")).append(Buildins.function().toString(token)).toString(); 
            originalData.chatbotURI = chatbotURI; 
            originalData.reqData = reqData; 
            originalData.serverRoot = serverRoot; 

            bodyStr = JacksonUtils.toJson(originalData); 
            sign = signService.sign(traceId, timeStr, bodyStr, appid, appkey); 
            body.originalData = originalData; 
            body.sign = sign; 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("5g消息模板提交审核，入参：traceid为：")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString("，body为：")).append(Buildins.function().toString(JacksonUtils.toJson(body))).toString()));
            result = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfAuditTemplateStructure>().setUrl(appAddr.getAddr().getOrDefault("AtomicCapabilities", "") + "/api/exec/msg/service").setOpenSsl(appAddr.getAddr().get("AtomicCapabilities-OpenSSL")).addHeader("traceId", traceId).addHeader("timestamp", timeStr).addHeader("apId", apid).addHeader("appId", appid).addHeader("apiCode", "audit-template").addHeader("apiVersion", "1").setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfAuditTemplateStructure.class)).getResult(); 
        } else {
        } 

        return result;
    } 

}
