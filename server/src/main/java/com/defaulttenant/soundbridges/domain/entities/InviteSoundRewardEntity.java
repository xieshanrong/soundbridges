package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.ReceiveStatusEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class InviteSoundRewardEntity {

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

    @Label("用户ID")
    public String userId;

    @Label("任务id")
    public Long taskId;

    @Label("领取状态：0-待领 1-已领 2-已过期")
    public ReceiveStatusEnum receiveStatus;

    @Label("领取时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime rewardTime;

    @Label("过期时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime expireTime;

    @Label("金额")
    public Long amount = 0L;

    @Label("活动材料配置id-对应受邀人活动一阶段id")
    public String materialConfigId;

    @Label("关联受邀记录id")
    public Long irId;

    @Label("招募系统任务id")
    public String raTaskId;

    @Label("招募系统节点id")
    public String raMaterialConfigId;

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

    public Long getTaskId() {
        return taskId;
    } 

    public void setTaskId(Long taskId) {
        this.taskId = taskId; 
    } 

    public ReceiveStatusEnum getReceiveStatus() {
        return receiveStatus;
    } 

    public void setReceiveStatus(ReceiveStatusEnum receiveStatus) {
        this.receiveStatus = receiveStatus; 
    } 

    public ZonedDateTime getRewardTime() {
        return rewardTime;
    } 

    public void setRewardTime(ZonedDateTime rewardTime) {
        this.rewardTime = rewardTime; 
    } 

    public ZonedDateTime getExpireTime() {
        return expireTime;
    } 

    public void setExpireTime(ZonedDateTime expireTime) {
        this.expireTime = expireTime; 
    } 

    public Long getAmount() {
        return amount;
    } 

    public void setAmount(Long amount) {
        this.amount = amount; 
    } 

    public String getMaterialConfigId() {
        return materialConfigId;
    } 

    public void setMaterialConfigId(String materialConfigId) {
        this.materialConfigId = materialConfigId; 
    } 

    public Long getIrId() {
        return irId;
    } 

    public void setIrId(Long irId) {
        this.irId = irId; 
    } 

    public String getRaTaskId() {
        return raTaskId;
    } 

    public void setRaTaskId(String raTaskId) {
        this.raTaskId = raTaskId; 
    } 

    public String getRaMaterialConfigId() {
        return raMaterialConfigId;
    } 

    public void setRaMaterialConfigId(String raMaterialConfigId) {
        this.raMaterialConfigId = raMaterialConfigId; 
    } 

}
