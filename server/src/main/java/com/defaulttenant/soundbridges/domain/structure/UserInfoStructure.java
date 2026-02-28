package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UserInfoStructure {

    public String userId;

    public String userPhone;

    public String userProfPicture;

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public String getUserPhone() {
        return userPhone;
    } 

    public void setUserPhone(String userPhone) {
        this.userPhone = userPhone; 
    } 

    public String getUserProfPicture() {
        return userProfPicture;
    } 

    public void setUserProfPicture(String userProfPicture) {
        this.userProfPicture = userProfPicture; 
    } 

}
