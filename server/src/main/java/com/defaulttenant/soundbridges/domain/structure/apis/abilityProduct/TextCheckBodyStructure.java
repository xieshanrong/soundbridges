package com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class TextCheckBodyStructure {

    public TextChecOriginalDataStructure originalData;

    public String sign;

    public TextChecOriginalDataStructure getOriginalData() {
        return originalData;
    } 

    public void setOriginalData(TextChecOriginalDataStructure originalData) {
        this.originalData = originalData; 
    } 

    public String getSign() {
        return sign;
    } 

    public void setSign(String sign) {
        this.sign = sign; 
    } 

}
