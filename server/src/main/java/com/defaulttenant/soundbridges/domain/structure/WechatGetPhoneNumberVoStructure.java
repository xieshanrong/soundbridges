package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class WechatGetPhoneNumberVoStructure {

    public String phoneNumber;

    public String countryCode;

    public String getPhoneNumber() {
        return phoneNumber;
    } 

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber; 
    } 

    public String getCountryCode() {
        return countryCode;
    } 

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode; 
    } 

}
