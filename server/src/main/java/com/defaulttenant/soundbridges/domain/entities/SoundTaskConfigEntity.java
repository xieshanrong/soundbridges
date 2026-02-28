package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.IsUseEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.TaskStatusEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class SoundTaskConfigEntity {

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

    @Label("任务标题")
    public String taskTitle;

    @Label("副标题")
    public String subtitle;

    @Label("任务编码")
    public String taskCode;

    @Label("任务状态")
    public TaskStatusEnum taskStatus = TaskStatusEnum.FIELD_0;

    @Label("顺序")
    public Long sortOrder;

    @Label("提示富文本")
    public String promptRichText;

    @Label("是否专属")
    public IsUseEnumEnum isPersonal = IsUseEnumEnum.FIELD_0;

    @Label("任务图片")
    public String pic;

    @Label("任务获取总金额")
    public String totalAmount;

    @Label("任务总数量")
    public Long totalQuantity;

    @Label("已领数量")
    public Long receivedQuantity;

    @Label("上一任务id")
    public Long previousTaskId;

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

    public String getTaskTitle() {
        return taskTitle;
    } 

    public void setTaskTitle(String taskTitle) {
        this.taskTitle = taskTitle; 
    } 

    public String getSubtitle() {
        return subtitle;
    } 

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle; 
    } 

    public String getTaskCode() {
        return taskCode;
    } 

    public void setTaskCode(String taskCode) {
        this.taskCode = taskCode; 
    } 

    public TaskStatusEnum getTaskStatus() {
        return taskStatus;
    } 

    public void setTaskStatus(TaskStatusEnum taskStatus) {
        this.taskStatus = taskStatus; 
    } 

    public Long getSortOrder() {
        return sortOrder;
    } 

    public void setSortOrder(Long sortOrder) {
        this.sortOrder = sortOrder; 
    } 

    public String getPromptRichText() {
        return promptRichText;
    } 

    public void setPromptRichText(String promptRichText) {
        this.promptRichText = promptRichText; 
    } 

    public IsUseEnumEnum getIsPersonal() {
        return isPersonal;
    } 

    public void setIsPersonal(IsUseEnumEnum isPersonal) {
        this.isPersonal = isPersonal; 
    } 

    public String getPic() {
        return pic;
    } 

    public void setPic(String pic) {
        this.pic = pic; 
    } 

    public String getTotalAmount() {
        return totalAmount;
    } 

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount; 
    } 

    public Long getTotalQuantity() {
        return totalQuantity;
    } 

    public void setTotalQuantity(Long totalQuantity) {
        this.totalQuantity = totalQuantity; 
    } 

    public Long getReceivedQuantity() {
        return receivedQuantity;
    } 

    public void setReceivedQuantity(Long receivedQuantity) {
        this.receivedQuantity = receivedQuantity; 
    } 

    public Long getPreviousTaskId() {
        return previousTaskId;
    } 

    public void setPreviousTaskId(Long previousTaskId) {
        this.previousTaskId = previousTaskId; 
    } 

}
