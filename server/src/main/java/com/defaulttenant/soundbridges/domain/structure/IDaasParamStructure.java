package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class IDaasParamStructure {

    public String userName;

    public String userIdNumber;

    public String userPhone;

    public String getUserName() {
        return userName;
    } 

    public void setUserName(String userName) {
        this.userName = userName; 
    } 

    public String getUserIdNumber() {
        return userIdNumber;
    } 

    public void setUserIdNumber(String userIdNumber) {
        this.userIdNumber = userIdNumber; 
    } 

    public String getUserPhone() {
        return userPhone;
    } 

    public void setUserPhone(String userPhone) {
        this.userPhone = userPhone; 
    } 

}
