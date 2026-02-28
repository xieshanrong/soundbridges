package com.defaulttenant.soundbridges.service.logics; 

import com.cola.custSpeechTranscription.cust.CustChatConApi; 
import com.cola.custSpeechTranscription.cust.CustMessageRequest; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.AsrCallBackParamStructure; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetAsROfflineTranscriptionCallbackCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CustChatConApi custChatConApi;

    public String getAsROfflineTranscriptionCallback(AsrCallBackParamStructure AsrParam, String userId) {
        CustMessageRequest reqParam = new CustMessageRequest();
        String result = "";
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getAsROfflineTranscriptionCallback入参：")).append(Buildins.function().toString(JacksonUtils.toJson(AsrParam))).append(Buildins.function().toString(",userId：")).append(Buildins.function().toString(userId)).toString()));
        if (Buildins.function().hasValue(AsrParam)) {
            if ((Buildins.function().equals(AsrParam.status, "4"))) {
                result = AsrParam.text; 
                reqParam.userId = userId; 
                reqParam.messageStr = AsrParam.text; 

                custChatConApi.sendAsrSayMessage(reqParam);
            } else if ((Buildins.function().equals(AsrParam.status, "9"))) {
                result = AsrParam.text; 
                reqParam.userId = userId; 
                reqParam.messageStr = AsrParam.text; 

                custChatConApi.sendAsrSayMessage(reqParam);
            } 

        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getAsROfflineTranscriptionCallback回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
