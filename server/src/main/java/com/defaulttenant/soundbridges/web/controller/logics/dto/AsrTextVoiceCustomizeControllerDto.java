package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.structure.AsrTextVoiceStructure; 

public class AsrTextVoiceCustomizeControllerDto {

    public AsrTextVoiceStructure asrTextVoiceParam;

    public AsrTextVoiceStructure getAsrTextVoiceParam() {
        return asrTextVoiceParam;
    } 

    public void setAsrTextVoiceParam(AsrTextVoiceStructure asrTextVoiceParam) {
        this.asrTextVoiceParam = asrTextVoiceParam; 
    } 

}
