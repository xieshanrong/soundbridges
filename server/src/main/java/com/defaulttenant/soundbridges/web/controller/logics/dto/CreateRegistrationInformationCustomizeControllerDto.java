package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class CreateRegistrationInformationCustomizeControllerDto {

    public Long activityId;

    public String code;

    public String userPhone;

    public String userName;

    public String userIdNumber;

    public Long getActivityId() {
        return activityId;
    } 

    public void setActivityId(Long activityId) {
        this.activityId = activityId; 
    } 

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

    public String getUserPhone() {
        return userPhone;
    } 

    public void setUserPhone(String userPhone) {
        this.userPhone = userPhone; 
    } 

    public String getUserName() {
        return userName;
    } 

    public void setUserName(String userName) {
        this.userName = userName; 
    } 

    public String getUserIdNumber() {
        return userIdNumber;
    } 

    public void setUserIdNumber(String userIdNumber) {
        this.userIdNumber = userIdNumber; 
    } 

}
