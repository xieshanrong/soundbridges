package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.ResultParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo.ApiReturnOfGetSpeechRecognizeStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo.AsrRequestBodyDataStructure; 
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
public class GetAsrMultiModelInterfaceNewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Resource
    private AppAddrProperties appAddr;

    public ResultParamStructure getAsrMultiModelInterfaceNew(GetSpeechRecognizeBodyStructure AsrParam) {
        String uuid = "";
        String authParm = "";
        String callbackUrl = "";
        String userId = "";
        ApiReturnOfGetSpeechRecognizeStructure resultParam = new ApiReturnOfGetSpeechRecognizeStructure();
        GetSpeechRecognizeBodyStructure list = new GetSpeechRecognizeBodyStructure();
        AsrRequestBodyDataStructure data = new AsrRequestBodyDataStructure();
        GetSpeechRecognizeBodyStructure AsrMultiBody = new GetSpeechRecognizeBodyStructure();
        String modal = "";
        ResultParamStructure result = new ResultParamStructure();
        uuid = getTraIdService.getTraId(); 
        authParm = naslConfigurationComponent.getCustomConfig("AsrTranscriptionAuth"); 
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        callbackUrl = (naslConfigurationComponent.getCustomConfig("AsrMultiModelInterfaceCallBackModel") + ("/" + (uuid + ("/" + userId)))); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getAsrMultiModelInterfaceNew入参dataLength:")).append(Buildins.function().toString(AsrParam.data)).append(Buildins.function().toString(",dataLength：")).append(Buildins.function().toString(Buildins.function().length(Buildins.function().listHead(AsrParam.data).content))).append(Buildins.function().toString(",uuid:")).append(Buildins.function().toString(uuid)).append(Buildins.function().toString(",userId:")).append(Buildins.function().toString(userId)).append(Buildins.function().toString(",callbaclUrl：")).append(Buildins.function().toString(callbackUrl)).append(Buildins.function().toString("，authParam：")).append(Buildins.function().toString(authParm)).toString()));
        resultParam = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfGetSpeechRecognizeStructure>().setUrl(appAddr.getAddr().getOrDefault("speechSynthesisDemo", "") + "/groupaceBwaXq/api/modelScope/asr/voice/speechRecognize").setOpenSsl(appAddr.getAddr().get("speechSynthesisDemo-OpenSSL")).addHeader("X-Callback-URL", callbackUrl).addHeader("Authorization", authParm).setBody(AsrParam).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfGetSpeechRecognizeStructure.class)).getResult(); 
        if ((Buildins.function().equals(resultParam.status, "completed"))) {
            result.code = "0"; 
            result.msg = "成功"; 
            result.userId = userId; 
            result.uuid = uuid; 

        } else {
            result.code = "1"; 
            result.msg = "失败"; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getAsrMultiModelInterfaceNew回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
