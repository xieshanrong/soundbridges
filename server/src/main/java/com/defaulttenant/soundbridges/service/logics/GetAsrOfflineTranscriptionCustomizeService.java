package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo.ApiReturnOfGetSubmitStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo.GetSubmitBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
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
public class GetAsrOfflineTranscriptionCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfGetSubmitStructure getAsrOfflineTranscription(GetSubmitBodyStructure AsrParam) {
        ApiReturnOfGetSubmitStructure result = new ApiReturnOfGetSubmitStructure();
        AsrParam.config.callback_url = (naslConfigurationComponent.getCustomConfig("AsrOfflineTranscriptionCallBack") + new StringBuilder().append(Buildins.function().toString("?userId=")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).toString()); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getAsrOfflineTranscription入参：")).append(Buildins.function().toString(JacksonUtils.toJson(AsrParam))).toString()));
        result = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfGetSubmitStructure>().setUrl(appAddr.getAddr().getOrDefault("speechSynthesisDemo", "") + "/api/v1/asr/long-audio/submit").setOpenSsl(appAddr.getAddr().get("speechSynthesisDemo-OpenSSL")).addHeader("Authorization", naslConfigurationComponent.getCustomConfig("AsrTranscriptionAuth")).setBody(AsrParam).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfGetSubmitStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getAsrOfflineTranscription回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
