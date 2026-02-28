package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo.GetSubmitBodyStructure; 

public class GetAsrOfflineTranscriptionCustomizeControllerDto {

    public GetSubmitBodyStructure AsrParam;

    public GetSubmitBodyStructure getAsrParam() {
        return AsrParam;
    } 

    public void setAsrParam(GetSubmitBodyStructure AsrParam) {
        this.AsrParam = AsrParam; 
    } 

}
