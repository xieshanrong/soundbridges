package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class RefreshTemplateBodyStructure {

    public String sign;

    public AuditTemplateOriginalDataStructure originalData;

    public String getSign() {
        return sign;
    } 

    public void setSign(String sign) {
        this.sign = sign; 
    } 

    public AuditTemplateOriginalDataStructure getOriginalData() {
        return originalData;
    } 

    public void setOriginalData(AuditTemplateOriginalDataStructure originalData) {
        this.originalData = originalData; 
    } 

}
