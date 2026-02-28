package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.ApiReturnOfGetTrainingStatusStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.GetTrainingStatusBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.TrainingStatusRequestStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.AesEncryptByEcbService; 
import com.defaulttenant.soundbridges.javalogic.GenerateSignService; 
import com.defaulttenant.soundbridges.javalogic.GetTimeStampService; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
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
public class GetTrainingStatusRequestCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private AesEncryptByEcbService aesEncryptByEcbService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetTimeStampService getTimeStampService;

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private GenerateSignService generateSignService;

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private SendBlankMesCustomizeService sendBlankMesCustomizeService;

    public ApiReturnOfGetTrainingStatusStructure getTrainingStatusRequest(String ph, String taskId) {
        GetTrainingStatusBodyStructure body = new GetTrainingStatusBodyStructure();
        TrainingStatusRequestStructure reqBody = new TrainingStatusRequestStructure();
        String reqBodyStr = "";
        String decPh = "";
        String appid = "";
        String timeStamp = "";
        String traceId = "";
        String sign = "";
        ApiReturnOfGetTrainingStatusStructure rsp = new ApiReturnOfGetTrainingStatusStructure();
        ApiReturnOfGetTrainingStatusStructure result = new ApiReturnOfGetTrainingStatusStructure();
        decPh = aesDecService.aesDec(ph); 
        reqBody.msisdn = aesEncryptByEcbService.aesEncryptByEcb(decPh); 
        reqBody.taskId = taskId; 

        reqBodyStr = JacksonUtils.toJson(reqBody); 
        appid = naslConfigurationComponent.getCustomConfig("trainingPlatformAppId"); 
        timeStamp = getTimeStampService.getTimeStamp(); 
        traceId = getTraIdService.getTraId(); 
        sign = generateSignService.generateSign(traceId, timeStamp, "getTrainingStatus", reqBodyStr); 
        body.body = reqBody; 
        body.sign = sign; 
        body.cmdType = "getTrainingStatus"; 
        body.timeStamp = timeStamp; 
        body.seq = traceId; 
        body.appId = appid; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("模型训练进度查询接口：手机号为：")).append(Buildins.function().toString(ph)).append(Buildins.function().toString("，请求body为：")).append(Buildins.function().toString(JacksonUtils.toJson(body))).toString()));
        rsp = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfGetTrainingStatusStructure>().setUrl(appAddr.getAddr().getOrDefault("trainingPlatform", "") + "/getTrainingStatus").setOpenSsl(appAddr.getAddr().get("trainingPlatform-OpenSSL")).setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfGetTrainingStatusStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("模型训练进度查询接口：手机号为：")).append(Buildins.function().toString(ph)).append(Buildins.function().toString("，响应为：")).append(Buildins.function().toString(JacksonUtils.toJson(rsp))).toString()));
        result = rsp; 
        if (Buildins.function().hasValue(rsp.body.status)) {
            if (((Buildins.function().equals(rsp.body.status, "failed")) || (Buildins.function().equals(rsp.body.status, "pullFailed")))) {
                sendBlankMesCustomizeService.sendBlankMes(new StringBuilder().append(Buildins.function().toString("86")).append(Buildins.function().toString(decPh)).toString(), "【中移互联】[中移无障碍]您的专属ASR模型训练失败，请打开小程序再次发起训练任务。 ");
            } else {
            } 

        } else {
        } 

        return result;
    } 

}
