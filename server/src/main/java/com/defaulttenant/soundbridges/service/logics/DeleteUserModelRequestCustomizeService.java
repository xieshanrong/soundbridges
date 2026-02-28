package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.ApiReturnOfDeleteUserModelStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.DeleteUserModelBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.DeleteUserModelStructure; 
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
public class DeleteUserModelRequestCustomizeService {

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

    public ApiReturnOfDeleteUserModelStructure deleteUserModelRequest(String ph, String modelId) {
        DeleteUserModelBodyStructure body = new DeleteUserModelBodyStructure();
        DeleteUserModelStructure reqBody = new DeleteUserModelStructure();
        String decPh = "";
        String reqBodyStr = "";
        String appid = "";
        String timeStamp = "";
        String traceId = "";
        String sign = "";
        ApiReturnOfDeleteUserModelStructure rsp = new ApiReturnOfDeleteUserModelStructure();
        ApiReturnOfDeleteUserModelStructure result = new ApiReturnOfDeleteUserModelStructure();
        decPh = aesDecService.aesDec(ph); 
        reqBody.modelId = modelId; 
        reqBody.msisdn = aesEncryptByEcbService.aesEncryptByEcb(decPh); 

        reqBodyStr = JacksonUtils.toJson(reqBody); 
        appid = naslConfigurationComponent.getCustomConfig("trainingPlatformAppId"); 
        timeStamp = getTimeStampService.getTimeStamp(); 
        traceId = getTraIdService.getTraId(); 
        sign = generateSignService.generateSign(traceId, timeStamp, "deleteUserModel", reqBodyStr); 
        body.appId = appid; 
        body.seq = traceId; 
        body.timeStamp = timeStamp; 
        body.cmdType = "deleteUserModel"; 
        body.sign = sign; 
        body.body = reqBody; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("模型删除接口：手机号为：")).append(Buildins.function().toString(ph)).append(Buildins.function().toString("，请求body为：")).append(Buildins.function().toString(JacksonUtils.toJson(body))).toString()));
        rsp = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfDeleteUserModelStructure>().setUrl(appAddr.getAddr().getOrDefault("trainingPlatform", "") + "/deleteUserModel").setOpenSsl(appAddr.getAddr().get("trainingPlatform-OpenSSL")).setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfDeleteUserModelStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("模型删除接口：手机号为：")).append(Buildins.function().toString(ph)).append(Buildins.function().toString("，响应为：")).append(Buildins.function().toString(JacksonUtils.toJson(rsp))).toString()));
        result = rsp; 
        return result;
    } 

}
