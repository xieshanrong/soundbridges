package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.SecondStageUploadVoStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.ApiReturnOfUploadSecondStageStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.UploadSecondStageBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.UploadSecondStageOriginalDataStructure; 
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
public class CloudUploadSecondStageCustomizeService {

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

    public ApiReturnOfUploadSecondStageStructure cloudUploadSecondStage(SecondStageUploadVoStructure vo) {
        String appid = "";
        String apid = "";
        String appkey = "";
        String timestr = "";
        String sign = "";
        String traceid = "";
        UploadSecondStageBodyStructure body = new UploadSecondStageBodyStructure();
        UploadSecondStageOriginalDataStructure originalData = new UploadSecondStageOriginalDataStructure();
        String bodyStr = "";
        ApiReturnOfUploadSecondStageStructure result = new ApiReturnOfUploadSecondStageStructure();
        appid = naslConfigurationComponent.getCustomConfig("messageAppID"); 
        apid = naslConfigurationComponent.getCustomConfig("messageApid"); 
        appkey = naslConfigurationComponent.getCustomConfig("messageAppKey"); 
        timestr = timestampService.timestamp(); 
        traceid = getTraIdService.getTraId(); 
        originalData.contentType = vo.contentType; 
        originalData.range = vo.range; 
        originalData.contentSize = vo.contentSize; 
        originalData.uploadTaskID = vo.uploadTaskID; 
        originalData.redirectionUrl = vo.redirectionUrl; 
        originalData.data = vo.data; 
        originalData.authorization = ""; 

        bodyStr = JacksonUtils.toJson(originalData); 
        sign = signService.sign(traceid, timestr, bodyStr, appid, appkey); 
        body.originalData = originalData; 
        body.sign = sign; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("云盘上传第二阶段，traceid为：")).append(Buildins.function().toString(traceid)).append(Buildins.function().toString("，入参为：")).append(Buildins.function().toString(JacksonUtils.toJson(body))).toString()));
        result = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfUploadSecondStageStructure>().setUrl(appAddr.getAddr().getOrDefault("cloudDiskAbility", "") + "/api/exec/FileTransfer").setOpenSsl(appAddr.getAddr().get("cloudDiskAbility-OpenSSL")).addHeader("traceId", traceid).addHeader("timestamp", timestr).addHeader("apId", apid).addHeader("appId", appid).addHeader("apiCode", "UploadFileRequest").addHeader("apiVersion", "1").setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfUploadSecondStageStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("云盘上传第二阶段，traceid为：")).append(Buildins.function().toString(traceid)).append(Buildins.function().toString("，返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
