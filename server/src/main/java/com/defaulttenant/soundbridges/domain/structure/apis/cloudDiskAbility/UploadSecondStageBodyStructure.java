package com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UploadSecondStageBodyStructure {

    public UploadSecondStageOriginalDataStructure originalData;

    public String sign;

    public UploadSecondStageOriginalDataStructure getOriginalData() {
        return originalData;
    } 

    public void setOriginalData(UploadSecondStageOriginalDataStructure originalData) {
        this.originalData = originalData; 
    } 

    public String getSign() {
        return sign;
    } 

    public void setSign(String sign) {
        this.sign = sign; 
    } 

}
