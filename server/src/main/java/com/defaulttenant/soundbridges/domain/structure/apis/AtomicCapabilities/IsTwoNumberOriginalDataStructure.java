package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class IsTwoNumberOriginalDataStructure {

    public String clientCode;

    public String key;

    public IsTwoNumberOpenDataRequestStructure openDataRequest;

    public String getClientCode() {
        return clientCode;
    } 

    public void setClientCode(String clientCode) {
        this.clientCode = clientCode; 
    } 

    public String getKey() {
        return key;
    } 

    public void setKey(String key) {
        this.key = key; 
    } 

    public IsTwoNumberOpenDataRequestStructure getOpenDataRequest() {
        return openDataRequest;
    } 

    public void setOpenDataRequest(IsTwoNumberOpenDataRequestStructure openDataRequest) {
        this.openDataRequest = openDataRequest; 
    } 

}
