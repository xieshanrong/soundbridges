package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class CurrentUserPhoneStructure {

    public String densePhone;

    public String phone;

    public String userId;

    public String getDensePhone() {
        return densePhone;
    } 

    public void setDensePhone(String densePhone) {
        this.densePhone = densePhone; 
    } 

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

}
