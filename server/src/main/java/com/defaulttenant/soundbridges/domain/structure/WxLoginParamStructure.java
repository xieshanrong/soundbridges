package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class WxLoginParamStructure {

    public UserInfoH5Structure userInfo;

    public RoleInfoDataStructure userRole;

    public String loginType;

    public Boolean isSucceed;

    public Boolean isFirstTime;

    public String inviteCode;

    public String inviteMsg;

    public UserInfoH5Structure getUserInfo() {
        return userInfo;
    } 

    public void setUserInfo(UserInfoH5Structure userInfo) {
        this.userInfo = userInfo; 
    } 

    public RoleInfoDataStructure getUserRole() {
        return userRole;
    } 

    public void setUserRole(RoleInfoDataStructure userRole) {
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

    public String getInviteCode() {
        return inviteCode;
    } 

    public void setInviteCode(String inviteCode) {
        this.inviteCode = inviteCode; 
    } 

    public String getInviteMsg() {
        return inviteMsg;
    } 

    public void setInviteMsg(String inviteMsg) {
        this.inviteMsg = inviteMsg; 
    } 

}
