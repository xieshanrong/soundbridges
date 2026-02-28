package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.ReRegisterStatusEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UserCancelRecordEntity {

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

    @Label("注销用户Id")
    @NotNull
    public String userId;

    @Label("注销用户名")
    public String userName;

    @Label("用户手机号")
    @NotNull
    public String phone;

    @Label("首次注册时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime registerTime;

    @Label("注销时间")
    @NotNull
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime cancelTime;

    @Label("注销渠道")
    public String cancelSource;

    @Label("注销原因")
    public String cancelReason;

    @Label("是否已重注册")
    @NotNull
    public ReRegisterStatusEnum isReRegister = ReRegisterStatusEnum.FIELD_0;

    @Label("重注册后的新用户ID")
    public String reRregisterUserId;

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

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
    } 

    public ZonedDateTime getRegisterTime() {
        return registerTime;
    } 

    public void setRegisterTime(ZonedDateTime registerTime) {
        this.registerTime = registerTime; 
    } 

    public ZonedDateTime getCancelTime() {
        return cancelTime;
    } 

    public void setCancelTime(ZonedDateTime cancelTime) {
        this.cancelTime = cancelTime; 
    } 

    public String getCancelSource() {
        return cancelSource;
    } 

    public void setCancelSource(String cancelSource) {
        this.cancelSource = cancelSource; 
    } 

    public String getCancelReason() {
        return cancelReason;
    } 

    public void setCancelReason(String cancelReason) {
        this.cancelReason = cancelReason; 
    } 

    public ReRegisterStatusEnum getIsReRegister() {
        return isReRegister;
    } 

    public void setIsReRegister(ReRegisterStatusEnum isReRegister) {
        this.isReRegister = isReRegister; 
    } 

    public String getReRregisterUserId() {
        return reRregisterUserId;
    } 

    public void setReRregisterUserId(String reRregisterUserId) {
        this.reRregisterUserId = reRregisterUserId; 
    } 

}
