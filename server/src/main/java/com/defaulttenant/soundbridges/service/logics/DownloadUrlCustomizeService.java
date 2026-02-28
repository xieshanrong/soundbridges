package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.ApiReturnOfDownloadRequestStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.DownloadRequestBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.DownloadRequestOriginalDataStructure; 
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
public class DownloadUrlCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private TimestampService timestampService;

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private SignService signService;

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfDownloadRequestStructure downloadUrl(String token, String userId, String contentId, String phone) {
        DownloadRequestBodyStructure body = new DownloadRequestBodyStructure();
        String traceId = "";
        String appid = "";
        String apid = "";
        String appkey = "";
        String timeStr = "";
        String sign = "";
        DownloadRequestOriginalDataStructure originalData = new DownloadRequestOriginalDataStructure();
        String bodystr = "";
        String channelId = "";
        ApiReturnOfDownloadRequestStructure result = new ApiReturnOfDownloadRequestStructure();
        channelId = naslConfigurationComponent.getCustomConfig("cloudDiskChannelId"); 
        appid = naslConfigurationComponent.getCustomConfig("messageAppID"); 
        apid = naslConfigurationComponent.getCustomConfig("messageApid"); 
        appkey = naslConfigurationComponent.getCustomConfig("messageAppKey"); 
        timeStr = timestampService.timestamp(); 
        traceId = getTraIdService.getTraId(); 
        originalData.accesstoken = token; 
        originalData.deviceid = userId; 
        originalData.contentID = contentId; 
        originalData.ownerMSISDN = phone; 
        originalData.channelid = channelId; 

        bodystr = JacksonUtils.toJson(originalData); 
        sign = signService.sign(traceId, timeStr, bodystr, appid, appkey); 
        body.originalData = originalData; 
        body.sign = sign; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("下载入参：traceid为：")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString("，body为：")).append(Buildins.function().toString(JacksonUtils.toJson(body))).toString()));
        result = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfDownloadRequestStructure>().setUrl(appAddr.getAddr().getOrDefault("cloudDiskAbility", "") + "/api/exec/FileTransfer").setOpenSsl(appAddr.getAddr().get("cloudDiskAbility-OpenSSL")).addHeader("traceId", traceId).addHeader("timestamp", timeStr).addHeader("apId", apid).addHeader("appId", appid).addHeader("apiCode", "downloadRequest").addHeader("apiVersion", "1").setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfDownloadRequestStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("下载入参：traceid为：")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString("，返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
