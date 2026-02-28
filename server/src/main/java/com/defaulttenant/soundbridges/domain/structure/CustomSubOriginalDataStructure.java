package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class CustomSubOriginalDataStructure {

    @Label("主叫号码")
    public String callingNumber;

    @Label("体验时长")
    public String expirationDate;

    public String getCallingNumber() {
        return callingNumber;
    } 

    public void setCallingNumber(String callingNumber) {
        this.callingNumber = callingNumber; 
    } 

    public String getExpirationDate() {
        return expirationDate;
    } 

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate; 
    } 

}
