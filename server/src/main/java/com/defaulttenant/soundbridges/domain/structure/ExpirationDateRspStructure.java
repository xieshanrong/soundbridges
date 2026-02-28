package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ExpirationDateRspStructure {

    public String ph;

    public String expirationDate;

    public String getPh() {
        return ph;
    } 

    public void setPh(String ph) {
        this.ph = ph; 
    } 

    public String getExpirationDate() {
        return expirationDate;
    } 

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate; 
    } 

}
