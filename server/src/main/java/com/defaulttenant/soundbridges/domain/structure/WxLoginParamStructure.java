package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRole; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class WxLoginParamStructure {

    public LCAPUser userInfo;

    public LCAPRole userRole;

    public String loginType;

    public Boolean isSucceed;

    public Boolean isFirstTime;

    public LCAPUser getUserInfo() {
        return userInfo;
    } 

    public void setUserInfo(LCAPUser userInfo) {
        this.userInfo = userInfo; 
    } 

    public LCAPRole getUserRole() {
        return userRole;
    } 

    public void setUserRole(LCAPRole userRole) {
        this.userRole = userRole; 
    } 

    public String getLoginType() {
        return loginType;
    } 

    public void setLoginType(String loginType) {
        this.loginType = loginType; 
    } 

    public Boolean getIsSucceed() {
        return isSucceed;
    } 

    public void setIsSucceed(Boolean isSucceed) {
        this.isSucceed = isSucceed; 
    } 

    public Boolean getIsFirstTime() {
        return isFirstTime;
    } 

    public void setIsFirstTime(Boolean isFirstTime) {
        this.isFirstTime = isFirstTime; 
    } 

}
