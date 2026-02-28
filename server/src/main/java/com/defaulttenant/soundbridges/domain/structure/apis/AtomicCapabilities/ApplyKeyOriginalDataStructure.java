package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApplyKeyOriginalDataStructure {

    public String apKey;

    public String clientCode;

    public String getApKey() {
        return apKey;
    } 

    public void setApKey(String apKey) {
        this.apKey = apKey; 
    } 

    public String getClientCode() {
        return clientCode;
    } 

    public void setClientCode(String clientCode) {
        this.clientCode = clientCode; 
    } 

}
