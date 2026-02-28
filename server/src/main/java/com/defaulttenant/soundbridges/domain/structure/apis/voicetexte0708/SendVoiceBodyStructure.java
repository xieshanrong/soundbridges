package com.defaulttenant.soundbridges.domain.structure.apis.voicetexte0708; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class SendVoiceBodyStructure {

    public OriginalDataStructure originalData;

    public String sign;

    public OriginalDataStructure getOriginalData() {
        return originalData;
    } 

    public void setOriginalData(OriginalDataStructure originalData) {
        this.originalData = originalData; 
    } 

    public String getSign() {
        return sign;
    } 

    public void setSign(String sign) {
        this.sign = sign; 
    } 

}
