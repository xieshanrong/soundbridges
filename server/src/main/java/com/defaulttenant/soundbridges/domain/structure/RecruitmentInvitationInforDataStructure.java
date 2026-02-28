package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class RecruitmentInvitationInforDataStructure {

    @Label("用户名称")
    public String userName;

    @Label("受邀人任务状态 0：未完成，1：已完成")
    public String inviteeTaskStatus;

    @Label("邀请人奖励状态 0：待领取，1：去领取，2：已领取，3：已达上限")
    public String inviterRewardStatus;

    @Label("是否目标用户 0：不是，1：是")
    public String isGoalUser;

    @Label("邀请人-领取-任务id")
    public String taskId;

    @Label("邀请人-领取-任务环节id")
    public String materialConfigId;

    @Label("领取的金额(单价)")
    public Long amount;

    @Label("奖励金记录id")
    public Long isrId;

    public String getUserName() {
        return userName;
    } 

    public void setUserName(String userName) {
        this.userName = userName; 
    } 

    public String getInviteeTaskStatus() {
        return inviteeTaskStatus;
    } 

    public void setInviteeTaskStatus(String inviteeTaskStatus) {
        this.inviteeTaskStatus = inviteeTaskStatus; 
    } 

    public String getInviterRewardStatus() {
        return inviterRewardStatus;
    } 

    public void setInviterRewardStatus(String inviterRewardStatus) {
        this.inviterRewardStatus = inviterRewardStatus; 
    } 

    public String getIsGoalUser() {
        return isGoalUser;
    } 

    public void setIsGoalUser(String isGoalUser) {
        this.isGoalUser = isGoalUser; 
    } 

    public String getTaskId() {
        return taskId;
    } 

    public void setTaskId(String taskId) {
        this.taskId = taskId; 
    } 

    public String getMaterialConfigId() {
        return materialConfigId;
    } 

    public void setMaterialConfigId(String materialConfigId) {
        this.materialConfigId = materialConfigId; 
    } 

    public Long getAmount() {
        return amount;
    } 

    public void setAmount(Long amount) {
        this.amount = amount; 
    } 

    public Long getIsrId() {
        return isrId;
    } 

    public void setIsrId(Long isrId) {
        this.isrId = isrId; 
    } 

}
