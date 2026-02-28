package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class IsTwoNumberServArgsStructure {

    public String phone;

    public String regTime;

    public String authCode;

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
    } 

    public String getRegTime() {
        return regTime;
    } 

    public void setRegTime(String regTime) {
        this.regTime = regTime; 
    } 

    public String getAuthCode() {
        return authCode;
    } 

    public void setAuthCode(String authCode) {
        this.authCode = authCode; 
    } 

}
