package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo.GetSpeechRecognizeBodyStructure; 

public class GetAsrMultiModelInterfaceNewCustomizeControllerDto {

    public GetSpeechRecognizeBodyStructure AsrParam;

    public GetSpeechRecognizeBodyStructure getAsrParam() {
        return AsrParam;
    } 

    public void setAsrParam(GetSpeechRecognizeBodyStructure AsrParam) {
        this.AsrParam = AsrParam; 
    } 

}
