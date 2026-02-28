package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.InsideUserTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.UserSourceEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.UserStatusEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class LCAPUser {

    @Label("主键")
    @NotNull
    public Long id;

    @Label("创建时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime createdTime;

    @Label("更新时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime updatedTime;

    @Label("用户ID")
    @NotNull
    public String userId;

    @Label("用户名")
    @NotNull
    public String userName;

    @Label("登录密码")
    public String password;

    @Label("手机号")
    public String phone;

    @Label("邮箱")
    public String email;

    @Label("昵称")
    public String displayName;

    @Label("状态")
    public UserStatusEnumEnum status = UserStatusEnumEnum.FIELD_Normal;

    @Label("用户来源")
    @NotNull
    public UserSourceEnumEnum source = UserSourceEnumEnum.FIELD_Normal;

    @Label("直属主管")
    public String directLeaderId;

    @Label("脱敏手机号码")
    public String densePhone;

    @Label("微信标识")
    public String openid;

    @Label("头像地址")
    public String proPictureUrl;

    @Label("是否是内部用户")
    public InsideUserTypeEnum insideUser = InsideUserTypeEnum.FIELD_0;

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

    public String getPassword() {
        return password;
    } 

    public void setPassword(String password) {
        this.password = password; 
    } 

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
    } 

    public String getEmail() {
        return email;
    } 

    public void setEmail(String email) {
        this.email = email; 
    } 

    public String getDisplayName() {
        return displayName;
    } 

    public void setDisplayName(String displayName) {
        this.displayName = displayName; 
    } 

    public UserStatusEnumEnum getStatus() {
        return status;
    } 

    public void setStatus(UserStatusEnumEnum status) {
        this.status = status; 
    } 

    public UserSourceEnumEnum getSource() {
        return source;
    } 

    public void setSource(UserSourceEnumEnum source) {
        this.source = source; 
    } 

    public String getDirectLeaderId() {
        return directLeaderId;
    } 

    public void setDirectLeaderId(String directLeaderId) {
        this.directLeaderId = directLeaderId; 
    } 

    public String getDensePhone() {
        return densePhone;
    } 

    public void setDensePhone(String densePhone) {
        this.densePhone = densePhone; 
    } 

    public String getOpenid() {
        return openid;
    } 

    public void setOpenid(String openid) {
        this.openid = openid; 
    } 

    public String getProPictureUrl() {
        return proPictureUrl;
    } 

    public void setProPictureUrl(String proPictureUrl) {
        this.proPictureUrl = proPictureUrl; 
    } 

    public InsideUserTypeEnum getInsideUser() {
        return insideUser;
    } 

    public void setInsideUser(InsideUserTypeEnum insideUser) {
        this.insideUser = insideUser; 
    } 

}
