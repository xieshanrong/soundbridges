package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class CustomSubStructure {

    public CustomSubOriginalDataStructure originalData;

    public String sign;

    public CustomSubOriginalDataStructure getOriginalData() {
        return originalData;
    } 

    public void setOriginalData(CustomSubOriginalDataStructure originalData) {
        this.originalData = originalData; 
    } 

    public String getSign() {
        return sign;
    } 

    public void setSign(String sign) {
        this.sign = sign; 
    } 

}
