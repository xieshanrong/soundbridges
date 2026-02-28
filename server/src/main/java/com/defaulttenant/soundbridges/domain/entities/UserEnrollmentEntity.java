package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.IsUseEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.RegistrationStatusEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.VerifyTypeEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UserEnrollmentEntity {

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

    @Label("用户 uuid")
    public String userId;

    @Label("活动 ID")
    public Long activityId;

    @Label("用户真实姓名")
    public String userName;

    @Label("用户手机号")
    public String userPhone;

    @Label("用户残疾证号")
    public String userIdNumber;

    @Label("残疾证图片地址")
    public String imgUrl;

    @Label("报名状态")
    public RegistrationStatusEnum registrationStatus = RegistrationStatusEnum.FIELD_4;

    @Label("报名提交时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime submissionTime;

    @Label("审核不通过原因")
    public String reason;

    @Label("是否已阅读细则")
    public Boolean isRead = false;

    @Label("活动过期时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime expTime;

    @Label("校验")
    public VerifyTypeEnum verify = VerifyTypeEnum.FIELD_0;

    @Label("脱敏手机")
    public String densePhone;

    @Label("脱敏用户身份证")
    public String denseUserIdNumber;

    @Label("脱敏用户名")
    public String denseUserName;

    @Label("是否删除，0-否；1-是")
    public IsUseEnumEnum isDelete = IsUseEnumEnum.FIELD_0;

    @Label("是否白名单")
    public IsUseEnumEnum isWhitelist = IsUseEnumEnum.FIELD_0;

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

    public Long getActivityId() {
        return activityId;
    } 

    public void setActivityId(Long activityId) {
        this.activityId = activityId; 
    } 

    public String getUserName() {
        return userName;
    } 

    public void setUserName(String userName) {
        this.userName = userName; 
    } 

    public String getUserPhone() {
        return userPhone;
    } 

    public void setUserPhone(String userPhone) {
        this.userPhone = userPhone; 
    } 

    public String getUserIdNumber() {
        return userIdNumber;
    } 

    public void setUserIdNumber(String userIdNumber) {
        this.userIdNumber = userIdNumber; 
    } 

    public String getImgUrl() {
        return imgUrl;
    } 

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl; 
    } 

    public RegistrationStatusEnum getRegistrationStatus() {
        return registrationStatus;
    } 

    public void setRegistrationStatus(RegistrationStatusEnum registrationStatus) {
        this.registrationStatus = registrationStatus; 
    } 

    public ZonedDateTime getSubmissionTime() {
        return submissionTime;
    } 

    public void setSubmissionTime(ZonedDateTime submissionTime) {
        this.submissionTime = submissionTime; 
    } 

    public String getReason() {
        return reason;
    } 

    public void setReason(String reason) {
        this.reason = reason; 
    } 

    public Boolean getIsRead() {
        return isRead;
    } 

    public void setIsRead(Boolean isRead) {
        this.isRead = isRead; 
    } 

    public ZonedDateTime getExpTime() {
        return expTime;
    } 

    public void setExpTime(ZonedDateTime expTime) {
        this.expTime = expTime; 
    } 

    public VerifyTypeEnum getVerify() {
        return verify;
    } 

    public void setVerify(VerifyTypeEnum verify) {
        this.verify = verify; 
    } 

    public String getDensePhone() {
        return densePhone;
    } 

    public void setDensePhone(String densePhone) {
        this.densePhone = densePhone; 
    } 

    public String getDenseUserIdNumber() {
        return denseUserIdNumber;
    } 

    public void setDenseUserIdNumber(String denseUserIdNumber) {
        this.denseUserIdNumber = denseUserIdNumber; 
    } 

    public String getDenseUserName() {
        return denseUserName;
    } 

    public void setDenseUserName(String denseUserName) {
        this.denseUserName = denseUserName; 
    } 

    public IsUseEnumEnum getIsDelete() {
        return isDelete;
    } 

    public void setIsDelete(IsUseEnumEnum isDelete) {
        this.isDelete = isDelete; 
    } 

    public IsUseEnumEnum getIsWhitelist() {
        return isWhitelist;
    } 

    public void setIsWhitelist(IsUseEnumEnum isWhitelist) {
        this.isWhitelist = isWhitelist; 
    } 

}
