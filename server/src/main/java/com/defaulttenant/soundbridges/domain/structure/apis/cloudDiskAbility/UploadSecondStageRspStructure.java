package com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UploadSecondStageRspStructure {

    public String successCode;

    public String getSuccessCode() {
        return successCode;
    } 

    public void setSuccessCode(String successCode) {
        this.successCode = successCode; 
    } 

}
