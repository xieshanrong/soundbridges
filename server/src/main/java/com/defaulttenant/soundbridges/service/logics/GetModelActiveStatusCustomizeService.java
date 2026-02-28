package com.defaulttenant.soundbridges.service.logics; 

import com.cola.standardLog.api.LogService; 
import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.ApiReturnOfGetModelActiveStatusStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.GetModelActiveStatusBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.ModelActiveStatusBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.GenerateSignService; 
import com.defaulttenant.soundbridges.javalogic.GetTimeStampService; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class GetModelActiveStatusCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LogService logService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private GetTimeStampService getTimeStampService;

    @Autowired
    private GenerateSignService generateSignService;

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfGetModelActiveStatusStructure getModelActiveStatus(String modelId) {
        GetModelActiveStatusBodyStructure reqBody = new GetModelActiveStatusBodyStructure();
        String appid = "";
        String timeStamp = "";
        String traceId = "";
        String sign = "";
        String reqBodyStr = "";
        ModelActiveStatusBodyStructure modelActiveStatusParam = new ModelActiveStatusBodyStructure();
        ApiReturnOfGetModelActiveStatusStructure result = new ApiReturnOfGetModelActiveStatusStructure();
        logService.logMethodInput("getModelActiveStatus", GlobalContext.getSessionVariable().currentUser.userId, modelId);
        if (Buildins.function().hasValue(modelId)) {
            modelActiveStatusParam.moduleId = modelId; 
            appid = naslConfigurationComponent.getCustomConfig("trainingPlatformAppId"); 
            reqBodyStr = JacksonUtils.toJson(modelActiveStatusParam); 
            traceId = getTraIdService.getTraId(); 
            timeStamp = getTimeStampService.getTimeStamp(); 
            sign = generateSignService.generateSign(traceId, timeStamp, "getModelActiveStatus", reqBodyStr); 
            reqBody.timeStamp = timeStamp; 
            reqBody.sign = sign; 
            reqBody.appId = appid; 
            reqBody.seq = traceId; 
            reqBody.cmdType = "getModelActiveStatus"; 
            reqBody.body = modelActiveStatusParam; 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("请求body为：")).append(Buildins.function().toString(JacksonUtils.toJson(reqBody))).toString()));
            result = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfGetModelActiveStatusStructure>().setUrl(appAddr.getAddr().getOrDefault("trainingPlatform", "") + "/getModelActiveStatus").setOpenSsl(appAddr.getAddr().get("trainingPlatform-OpenSSL")).setBody(reqBody).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfGetModelActiveStatusStructure.class)).getResult(); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("返回值：")).append(Buildins.function().toString(result)).toString()));
        } else {
        } 

        return result;
    } 

}
