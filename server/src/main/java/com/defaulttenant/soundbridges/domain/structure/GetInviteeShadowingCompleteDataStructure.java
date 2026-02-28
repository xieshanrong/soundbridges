package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class GetInviteeShadowingCompleteDataStructure {

    @Label("用户名-脱敏")
    public String name;

    @Label("已读-文本")
    public String read;

    @Label("未读-文本")
    public String unread;

    @Label("奖励状态 1：待领取，2：可领取，3：已完成")
    public String rewardStatus;

    @Label("邀请人-领取-任务id")
    public String taskId;

    @Label("邀请人-领取-任务环节id")
    public String materialConfigId;

    @Label("当前用户领取项：0：未领取，1：领取20，2：领取50，3：领取100，完成")
    public String currentUserClaimItems;

    @Label("受邀人当前环节的id")
    public String inviteeMaterialConfigId;

    @Label("用户id")
    public String userId;

    @Label("受邀人当前读取得数量")
    public Long inviteeReadNum;

    @Label("金额")
    public Long amount;

    public String getName() {
        return name;
    } 

    public void setName(String name) {
        this.name = name; 
    } 

    public String getRead() {
        return read;
    } 

    public void setRead(String read) {
        this.read = read; 
    } 

    public String getUnread() {
        return unread;
    } 

    public void setUnread(String unread) {
        this.unread = unread; 
    } 

    public String getRewardStatus() {
        return rewardStatus;
    } 

    public void setRewardStatus(String rewardStatus) {
        this.rewardStatus = rewardStatus; 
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

    public String getCurrentUserClaimItems() {
        return currentUserClaimItems;
    } 

    public void setCurrentUserClaimItems(String currentUserClaimItems) {
        this.currentUserClaimItems = currentUserClaimItems; 
    } 

    public String getInviteeMaterialConfigId() {
        return inviteeMaterialConfigId;
    } 

    public void setInviteeMaterialConfigId(String inviteeMaterialConfigId) {
        this.inviteeMaterialConfigId = inviteeMaterialConfigId; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public Long getInviteeReadNum() {
        return inviteeReadNum;
    } 

    public void setInviteeReadNum(Long inviteeReadNum) {
        this.inviteeReadNum = inviteeReadNum; 
    } 

    public Long getAmount() {
        return amount;
    } 

    public void setAmount(Long amount) {
        this.amount = amount; 
    } 

}
