package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UserDataStructure {

    @Label("用户信息")
    public UserInfoH5Structure userInfo;

    @Label("用户角色")
    public RoleInfoDataStructure userRole;

    @Label("登录类型：网关、登录组件")
    public String loginType;

    @Label("第一次登录")
    public Boolean isFirstTime;

    @Label("点击退出登录后不主动登录")
    public Boolean isCheckLogout = false;

    @Label("是否是App")
    public Boolean isApp;

    @Label("登录组件是否登录")
    public Boolean isLoginCompent;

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

    public Boolean getIsLoginCompent() {
        return isLoginCompent;
    } 

    public void setIsLoginCompent(Boolean isLoginCompent) {
        this.isLoginCompent = isLoginCompent; 
    } 

}
