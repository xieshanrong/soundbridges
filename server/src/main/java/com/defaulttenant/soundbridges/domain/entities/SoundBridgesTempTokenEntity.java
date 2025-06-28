package com.defaulttenant.soundbridges.domain.entities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 
import com.fasterxml.jackson.annotation.JsonFormat; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class SoundBridgesTempTokenEntity {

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

    @Label("用户id")
    public String userId;

    @Label("用户名称")
    public String userName;

    @Label("用户登录应用临时token")
    public String token;

    @Label("过期时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime expTime;

    @Label("登录类型")
    public String loginType;

    @Label("登录ip")
    public String loginIp;

    @Label("登录地点")
    public String loginAddress;

    @Label("浏览器")
    public String loginBrowser;

    @Label("操作系统")
    public String loginOperatingSystem;

    @Label("登录状态：1最新登录，0旧登录")
    public String loginStaus;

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

    public String getToken() {
        return token;
    } 

    public void setToken(String token) {
        this.token = token; 
    } 

    public ZonedDateTime getExpTime() {
        return expTime;
    } 

    public void setExpTime(ZonedDateTime expTime) {
        this.expTime = expTime; 
    } 

    public String getLoginType() {
        return loginType;
    } 

    public void setLoginType(String loginType) {
        this.loginType = loginType; 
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

    public String getLoginBrowser() {
        return loginBrowser;
    } 

    public void setLoginBrowser(String loginBrowser) {
        this.loginBrowser = loginBrowser; 
    } 

    public String getLoginOperatingSystem() {
        return loginOperatingSystem;
    } 

    public void setLoginOperatingSystem(String loginOperatingSystem) {
        this.loginOperatingSystem = loginOperatingSystem; 
    } 

    public String getLoginStaus() {
        return loginStaus;
    } 

    public void setLoginStaus(String loginStaus) {
        this.loginStaus = loginStaus; 
    } 

}
