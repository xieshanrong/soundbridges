package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo.ApiReturnOfGetSpeechRecognizeStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo.GetSpeechRecognizeBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class GetAsrMultiModelInterfaceCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfGetSpeechRecognizeStructure getAsrMultiModelInterface(GetSpeechRecognizeBodyStructure AsrParam) {
        String uuid = "";
        String authParm = "";
        String callbackUrl = "";
        String userId = "";
        ApiReturnOfGetSpeechRecognizeStructure result = new ApiReturnOfGetSpeechRecognizeStructure();
        uuid = getTraIdService.getTraId(); 
        authParm = naslConfigurationComponent.getCustomConfig("AsrTranscriptionAuth"); 
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        callbackUrl = (naslConfigurationComponent.getCustomConfig("AsrMultiModelInterfaceCallBack") + ("/" + (uuid + ("/" + userId)))); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getAsrMultiModelInterface入参dataLength：")).append(Buildins.function().toString(AsrParam.data)).append(Buildins.function().toString(",uuid:")).append(Buildins.function().toString(uuid)).append(Buildins.function().toString(",userId:")).append(Buildins.function().toString(userId)).append(Buildins.function().toString(",callbaclUrl：")).append(Buildins.function().toString(callbackUrl)).append(Buildins.function().toString("，authParam：")).append(Buildins.function().toString(authParm)).toString()));
        result = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfGetSpeechRecognizeStructure>().setUrl(appAddr.getAddr().getOrDefault("speechSynthesisDemo", "") + "/groupaceBwaXq/api/modelScope/asr/voice/speechRecognize").setOpenSsl(appAddr.getAddr().get("speechSynthesisDemo-OpenSSL")).addHeader("X-Callback-URL", callbackUrl).addHeader("Authorization", authParm).setBody(AsrParam).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfGetSpeechRecognizeStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getAsrMultiModelInterface回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
