package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRole; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UserDataStructure {

    @Label("用户信息")
    public LCAPUser userInfo;

    @Label("用户角色")
    public LCAPRole userRole;

    @Label("登录类型：网关、登录组件")
    public String loginType;

    @Label("第一次登录")
    public Boolean isFirstTime;

    @Label("点击退出登录后不主动登录")
    public Boolean isCheckLogout = false;

    @Label("是否是App")
    public Boolean isApp;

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

    public Boolean getIsFirstTime() {
        return isFirstTime;
    } 

    public void setIsFirstTime(Boolean isFirstTime) {
        this.isFirstTime = isFirstTime; 
    } 

    public Boolean getIsCheckLogout() {
        return isCheckLogout;
    } 

    public void setIsCheckLogout(Boolean isCheckLogout) {
        this.isCheckLogout = isCheckLogout; 
    } 

    public Boolean getIsApp() {
        return isApp;
    } 

    public void setIsApp(Boolean isApp) {
        this.isApp = isApp; 
    } 

}
