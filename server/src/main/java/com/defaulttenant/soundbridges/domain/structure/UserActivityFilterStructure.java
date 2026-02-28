package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.domain.enumeration.IdentityVerificationStatusEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.RewardStatusEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.TaskNameEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.TaskProgressEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UserActivityFilterStructure {

    public String phone;

    public String userId;

    public String userNumber;

    public String userName;

    @Label("身份核验状态")
    public IdentityVerificationStatusEnumEnum identityVerificationStatus;

    @Label("任务id")
    public String taskId;

    @Label("任务进度")
    public TaskProgressEnumEnum taskProgress;

    @Label("奖励状态")
    public RewardStatusEnumEnum rewardStatus;

    public TaskNameEnum taskName;

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public String getUserNumber() {
        return userNumber;
    } 

    public void setUserNumber(String userNumber) {
        this.userNumber = userNumber; 
    } 

    public String getUserName() {
        return userName;
    } 

    public void setUserName(String userName) {
        this.userName = userName; 
    } 

    public IdentityVerificationStatusEnumEnum getIdentityVerificationStatus() {
        return identityVerificationStatus;
    } 

    public void setIdentityVerificationStatus(IdentityVerificationStatusEnumEnum identityVerificationStatus) {
        this.identityVerificationStatus = identityVerificationStatus; 
    } 

    public String getTaskId() {
        return taskId;
    } 

    public void setTaskId(String taskId) {
        this.taskId = taskId; 
    } 

    public TaskProgressEnumEnum getTaskProgress() {
        return taskProgress;
    } 

    public void setTaskProgress(TaskProgressEnumEnum taskProgress) {
        this.taskProgress = taskProgress; 
    } 

    public RewardStatusEnumEnum getRewardStatus() {
        return rewardStatus;
    } 

    public void setRewardStatus(RewardStatusEnumEnum rewardStatus) {
        this.rewardStatus = rewardStatus; 
    } 

    public TaskNameEnum getTaskName() {
        return taskName;
    } 

    public void setTaskName(TaskNameEnum taskName) {
        this.taskName = taskName; 
    } 

}
