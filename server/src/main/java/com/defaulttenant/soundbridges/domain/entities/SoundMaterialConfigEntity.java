package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.TaskStatusEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class SoundMaterialConfigEntity {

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

    @Label("活动ID")
    public Long activityId;

    @Label("任务项配置ID")
    public Long taskId;

    @Label("状态")
    public TaskStatusEnum status;

    @Label("奖励金额")
    public String rewardAmount;

    @Label("奖励配置产品名称")
    public String aeaProdName;

    @Label("数量")
    public Long quantity;

    @Label("用户ID")
    public String userId;

    @Label("材料名称")
    public String materialName;

    @Label("材料图片")
    public String materialPic;

    @Label("剩余数量")
    public Long remainingQuantity;

    @Label("活动奖励配置id")
    public Long activityResourceAllocationId;

    @Label("已下发数量")
    public Long issuedQuantity;

    @Label("排序")
    public Long sortOrder;

    @Label("显示金额")
    public String displayAmount;

    @Label("领取次数")
    public Long claimTimes;

    @Label("副名称")
    public String subName;

    @Label("乐观锁版本号，用于库存扣减并发控制，更新时自增1")
    @NotNull
    public Long version = 0L;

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

    public Long getActivityId() {
        return activityId;
    } 

    public void setActivityId(Long activityId) {
        this.activityId = activityId; 
    } 

    public Long getTaskId() {
        return taskId;
    } 

    public void setTaskId(Long taskId) {
        this.taskId = taskId; 
    } 

    public TaskStatusEnum getStatus() {
        return status;
    } 

    public void setStatus(TaskStatusEnum status) {
        this.status = status; 
    } 

    public String getRewardAmount() {
        return rewardAmount;
    } 

    public void setRewardAmount(String rewardAmount) {
        this.rewardAmount = rewardAmount; 
    } 

    public String getAeaProdName() {
        return aeaProdName;
    } 

    public void setAeaProdName(String aeaProdName) {
        this.aeaProdName = aeaProdName; 
    } 

    public Long getQuantity() {
        return quantity;
    } 

    public void setQuantity(Long quantity) {
        this.quantity = quantity; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public String getMaterialName() {
        return materialName;
    } 

    public void setMaterialName(String materialName) {
        this.materialName = materialName; 
    } 

    public String getMaterialPic() {
        return materialPic;
    } 

    public void setMaterialPic(String materialPic) {
        this.materialPic = materialPic; 
    } 

    public Long getRemainingQuantity() {
        return remainingQuantity;
    } 

    public void setRemainingQuantity(Long remainingQuantity) {
        this.remainingQuantity = remainingQuantity; 
    } 

    public Long getActivityResourceAllocationId() {
        return activityResourceAllocationId;
    } 

    public void setActivityResourceAllocationId(Long activityResourceAllocationId) {
        this.activityResourceAllocationId = activityResourceAllocationId; 
    } 

    public Long getIssuedQuantity() {
        return issuedQuantity;
    } 

    public void setIssuedQuantity(Long issuedQuantity) {
        this.issuedQuantity = issuedQuantity; 
    } 

    public Long getSortOrder() {
        return sortOrder;
    } 

    public void setSortOrder(Long sortOrder) {
        this.sortOrder = sortOrder; 
    } 

    public String getDisplayAmount() {
        return displayAmount;
    } 

    public void setDisplayAmount(String displayAmount) {
        this.displayAmount = displayAmount; 
    } 

    public Long getClaimTimes() {
        return claimTimes;
    } 

    public void setClaimTimes(Long claimTimes) {
        this.claimTimes = claimTimes; 
    } 

    public String getSubName() {
        return subName;
    } 

    public void setSubName(String subName) {
        this.subName = subName; 
    } 

    public Long getVersion() {
        return version;
    } 

    public void setVersion(Long version) {
        this.version = version; 
    } 

}
