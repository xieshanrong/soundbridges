package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.ActivityTypeEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ActivityResourceCollectionRecordEntity {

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

    @Label("领取用户id")
    public String userId;

    @Label("领取活动资源id")
    public Long activityResourceId;

    @Label("领取状态，-2:请求接口异常，-1：请求接口失败，5：成功，4：办理失败")
    public String claimStatus;

    @Label("结果获取时间(回调或查询)")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime resultTime;

    @Label("活动任务id")
    public Long taskId;

    @Label("活动任务环节id")
    public Long taskStageId;

    @Label("流水号")
    public String channelNo;

    @Label("订单号")
    public String orderNo;

    @Label("奖励记录id")
    public Long soundRewardId;

    @Label("异常信息")
    public String statusMsg;

    @Label("接口办理状态 ：-1:异常，0:失败,1:成功")
    public String status;

    @Label("请求参数")
    public String requestParameter;

    @Label("响应参数")
    public String responseParameter;

    @Label("活动类型 1：活动1，2：活动-招募")
    public ActivityTypeEnum type;

    @Label("办理结果回调")
    public String orderCallback;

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

    public Long getActivityResourceId() {
        return activityResourceId;
    } 

    public void setActivityResourceId(Long activityResourceId) {
        this.activityResourceId = activityResourceId; 
    } 

    public String getClaimStatus() {
        return claimStatus;
    } 

    public void setClaimStatus(String claimStatus) {
        this.claimStatus = claimStatus; 
    } 

    public ZonedDateTime getResultTime() {
        return resultTime;
    } 

    public void setResultTime(ZonedDateTime resultTime) {
        this.resultTime = resultTime; 
    } 

    public Long getTaskId() {
        return taskId;
    } 

    public void setTaskId(Long taskId) {
        this.taskId = taskId; 
    } 

    public Long getTaskStageId() {
        return taskStageId;
    } 

    public void setTaskStageId(Long taskStageId) {
        this.taskStageId = taskStageId; 
    } 

    public String getChannelNo() {
        return channelNo;
    } 

    public void setChannelNo(String channelNo) {
        this.channelNo = channelNo; 
    } 

    public String getOrderNo() {
        return orderNo;
    } 

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo; 
    } 

    public Long getSoundRewardId() {
        return soundRewardId;
    } 

    public void setSoundRewardId(Long soundRewardId) {
        this.soundRewardId = soundRewardId; 
    } 

    public String getStatusMsg() {
        return statusMsg;
    } 

    public void setStatusMsg(String statusMsg) {
        this.statusMsg = statusMsg; 
    } 

    public String getStatus() {
        return status;
    } 

    public void setStatus(String status) {
        this.status = status; 
    } 

    public String getRequestParameter() {
        return requestParameter;
    } 

    public void setRequestParameter(String requestParameter) {
        this.requestParameter = requestParameter; 
    } 

    public String getResponseParameter() {
        return responseParameter;
    } 

    public void setResponseParameter(String responseParameter) {
        this.responseParameter = responseParameter; 
    } 

    public ActivityTypeEnum getType() {
        return type;
    } 

    public void setType(ActivityTypeEnum type) {
        this.type = type; 
    } 

    public String getOrderCallback() {
        return orderCallback;
    } 

    public void setOrderCallback(String orderCallback) {
        this.orderCallback = orderCallback; 
    } 

}
