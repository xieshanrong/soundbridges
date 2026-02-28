package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.TextToSpeechRecordingEntity; 
import com.defaulttenant.soundbridges.domain.structure.TextVoiceBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8DDF63ECEF9E2859D964FC71B21CF287; 
import com.defaulttenant.soundbridges.service.entities.TextToSpeechRecordingEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class TextVoiceCallbackCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTextSpeechCustomizeService getTextSpeechCustomizeService;

    @Autowired
    private TextToSpeechRecordingEntityService textToSpeechRecordingEntityService;

    public void textVoiceCallback(TextVoiceBodyStructure body) {
        LambdaParamWrapper<TextVoiceBodyStructure> bodyWrapper = new LambdaParamWrapper<>(body);
        AnonymousStructure_8DDF63ECEF9E2859D964FC71B21CF287 rsp = new AnonymousStructure_8DDF63ECEF9E2859D964FC71B21CF287();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("文字转语音回调的入参结果：")).append(Buildins.function().toString(bodyWrapper.param.originalData.result)).append(Buildins.function().toString("，uuid为：")).append(Buildins.function().toString(bodyWrapper.param.uuid)).toString()));
        if ((Buildins.function().hasValue(bodyWrapper.param.uuid) && Buildins.function().hasValue(bodyWrapper.param.originalData.voice))) {
            rsp = getTextSpeechCustomizeService.getTextSpeech(bodyWrapper.param.uuid, null); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("文字转语音回调的入参结果：")).append(Buildins.function().toString(bodyWrapper.param.originalData.result)).append(Buildins.function().toString("，uuid为：")).append(Buildins.function().toString(bodyWrapper.param.uuid)).append(Buildins.function().toString("，查询出来的")).append(Buildins.function().toString(rsp)).toString()));
            if (Buildins.function().hasValue(rsp)) {
                rsp.textToSpeechRecording.voice = bodyWrapper.param.originalData.voice; 
                rsp.textToSpeechRecording.uuid = bodyWrapper.param.uuid; 

            } else {
                rsp.textToSpeechRecording = Buildins.function().newWithInitiation(new TextToSpeechRecordingEntity(), _bean1 -> {
    _bean1.voice = bodyWrapper.param.originalData.voice; 
    _bean1.uuid = bodyWrapper.param.uuid; 
} ); 
            } 

            textToSpeechRecordingEntityService.createOrUpdate(rsp.textToSpeechRecording, null);
        } else {
        } 

        return ;
    } 

}
