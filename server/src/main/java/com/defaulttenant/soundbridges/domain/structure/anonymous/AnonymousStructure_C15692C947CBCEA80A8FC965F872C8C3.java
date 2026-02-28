package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.RegistrationStatusEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.VerifyTypeEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_C15692C947CBCEA80A8FC965F872C8C3 {

    public String userId;

    public Long activityId;

    public String userPhone;

    public String userIdNumber;

    public RegistrationStatusEnum registrationStatus;

    public Boolean isRead;

    public ZonedDateTime submissionTime;

    public String densePhone;

    public String denseUserIdNumber;

    public String denseUserName;

    public VerifyTypeEnum verify;

    public ZonedDateTime expTime;

    public Long id;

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

    public RegistrationStatusEnum getRegistrationStatus() {
        return registrationStatus;
    } 

    public void setRegistrationStatus(RegistrationStatusEnum registrationStatus) {
        this.registrationStatus = registrationStatus; 
    } 

    public Boolean getIsRead() {
        return isRead;
    } 

    public void setIsRead(Boolean isRead) {
        this.isRead = isRead; 
    } 

    public ZonedDateTime getSubmissionTime() {
        return submissionTime;
    } 

    public void setSubmissionTime(ZonedDateTime submissionTime) {
        this.submissionTime = submissionTime; 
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

    public VerifyTypeEnum getVerify() {
        return verify;
    } 

    public void setVerify(VerifyTypeEnum verify) {
        this.verify = verify; 
    } 

    public ZonedDateTime getExpTime() {
        return expTime;
    } 

    public void setExpTime(ZonedDateTime expTime) {
        this.expTime = expTime; 
    } 

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

}
