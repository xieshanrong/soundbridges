package com.defaulttenant.soundbridges.domain.entities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.defaulttenant.soundbridges.domain.enumeration.LoginStatusEnumEnum; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class SoundBridgesLoginlogEntity {

    @Label("主键")
    @NotNull
    public Long id;

    @Label("创建时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime createdTime;

    @Label("更新时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime updatedTime;

    @Label("创建者")
    public String createdBy;

    @Label("更新者")
    public String updatedBy;

    @Label("用户userIDID")
    public String userId;

    @Label("登录用户账号")
    public String userName;

    @Label("登录用户名称")
    public String displayName;

    @Label("登录用户ip")
    public String loginIp;

    @Label("登录用户地址")
    public String loginAddress;

    @Label("登录用户时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime loginTime;

    @Label("登录状态")
    public LoginStatusEnumEnum loginStatus;

    @Label("登录人手机号")
    public String loginPhone;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public ZonedDateTime getCreatedTime() {
        return createdTime;
    } 

    public void setCreatedTime(ZonedDateTime createdTime) {
        this.createdTime = createdTime; 
    } 

    public ZonedDateTime getUpdatedTime() {
        return updatedTime;
    } 

    public void setUpdatedTime(ZonedDateTime updatedTime) {
        this.updatedTime = updatedTime; 
    } 

    public String getCreatedBy() {
        return createdBy;
    } 

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy; 
    } 

    public String getUpdatedBy() {
        return updatedBy;
    } 

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public String getUserName() {
        return userName;
    } 

    public void setUserName(String userName) {
        this.userName = userName; 
    } 

    public String getDisplayName() {
        return displayName;
    } 

    public void setDisplayName(String displayName) {
        this.displayName = displayName; 
    } 

    public String getLoginIp() {
        return loginIp;
    } 

    public void setLoginIp(String loginIp) {
        this.loginIp = loginIp; 
    } 

    public String getLoginAddress() {
        return loginAddress;
    } 

    public void setLoginAddress(String loginAddress) {
        this.loginAddress = loginAddress; 
    } 

    public ZonedDateTime getLoginTime() {
        return loginTime;
    } 

    public void setLoginTime(ZonedDateTime loginTime) {
        this.loginTime = loginTime; 
    } 

    public LoginStatusEnumEnum getLoginStatus() {
        return loginStatus;
    } 

    public void setLoginStatus(LoginStatusEnumEnum loginStatus) {
        this.loginStatus = loginStatus; 
    } 

    public String getLoginPhone() {
        return loginPhone;
    } 

    public void setLoginPhone(String loginPhone) {
        this.loginPhone = loginPhone; 
    } 

}
