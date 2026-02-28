package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.AsrTextVoiceStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo.AsrRequestBodyConfigStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo.AsrRequestBodyDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo.GetSpeechRecognizeBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo.GetSubmitBodyStructure; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class AsrTextVoiceCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private GetAsrOfflineTranscriptionCustomizeService getAsrOfflineTranscriptionCustomizeService;

    @Autowired
    private GetAsrMultiModelInterfaceCustomizeService getAsrMultiModelInterfaceCustomizeService;

    public void asrTextVoice(AsrTextVoiceStructure asrTextVoiceParam) {
        GetSubmitBodyStructure AsrParam = new GetSubmitBodyStructure();
        GetSpeechRecognizeBodyStructure multiModelParamList = new GetSpeechRecognizeBodyStructure();
        LambdaParamWrapper<AsrRequestBodyDataStructure> multiModelParam = new LambdaParamWrapper<>(new AsrRequestBodyDataStructure());
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用asrTextVoice接口入参type：")).append(Buildins.function().toString(asrTextVoiceParam.type)).append(Buildins.function().toString("，fileUrl:")).append(Buildins.function().toString(asrTextVoiceParam.fileUrl)).append(Buildins.function().toString("，content:")).append(Buildins.function().toString(Buildins.function().length(asrTextVoiceParam.content))).append(Buildins.function().toString("，engineld:")).append(Buildins.function().toString(asrTextVoiceParam.engineId)).append(Buildins.function().toString("，fileName：")).append(Buildins.function().toString(asrTextVoiceParam.filename)).append(Buildins.function().toString("，userId：")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).toString()));
        if ((Buildins.function().equals(asrTextVoiceParam.type, "1"))) {
            LCAP_LOGGER.info(Buildins.function().toString("执行到这里了吗？"));
            AsrParam.file_url = asrTextVoiceParam.fileUrl; 
            AsrParam.job_id = getTraIdService.getTraId(); 
            AsrParam.status = "0"; 
            AsrParam.config = Buildins.function().newWithInitiation(new AsrRequestBodyConfigStructure(), _bean1 -> {
    _bean1.type = "0"; 
} ); 

            LCAP_LOGGER.info(Buildins.function().toString("执行到这里了吗？2"));
            getAsrOfflineTranscriptionCustomizeService.getAsrOfflineTranscription(AsrParam);
        } else {
            multiModelParam.param.content = asrTextVoiceParam.content; 
            multiModelParam.param.filename = asrTextVoiceParam.filename; 
            multiModelParam.param.engineId = asrTextVoiceParam.engineId; 

            multiModelParamList.data = Buildins.function().newWithInitiation(new ArrayList<AsrRequestBodyDataStructure>(), _list1 -> {
    _list1.add(multiModelParam.param);
} ); 

            getAsrMultiModelInterfaceCustomizeService.getAsrMultiModelInterface(multiModelParamList);
        } 

        return ;
    } 

}
