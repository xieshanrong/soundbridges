package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class MsgServiceAddBlankBodyStructure {

    public MsgServiceAddBlankOriginalDataStructure originalData;

    public String sign;

    public MsgServiceAddBlankOriginalDataStructure getOriginalData() {
        return originalData;
    } 

    public void setOriginalData(MsgServiceAddBlankOriginalDataStructure originalData) {
        this.originalData = originalData; 
    } 

    public String getSign() {
        return sign;
    } 

    public void setSign(String sign) {
        this.sign = sign; 
    } 

}
