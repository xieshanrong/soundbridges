package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class NewCallsubscriptOriginalDataStructure {

    public String number;

    public String token;

    public String subAppType;

    public String getNumber() {
        return number;
    } 

    public void setNumber(String number) {
        this.number = number; 
    } 

    public String getToken() {
        return token;
    } 

    public void setToken(String token) {
        this.token = token; 
    } 

    public String getSubAppType() {
        return subAppType;
    } 

    public void setSubAppType(String subAppType) {
        this.subAppType = subAppType; 
    } 

}
