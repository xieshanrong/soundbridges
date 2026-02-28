package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.ConfigTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.TaskStatusEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class SoundTaskDetailConfigEntity {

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

    @Label("任务文本")
    public String taskText;

    @Label("任务编码")
    public String taskCode;

    @Label("状态")
    public TaskStatusEnum status;

    @Label("顺序")
    public Long sortOrder;

    @Label("类型，0-任务配置，1-活动规则，2-常见问题")
    public ConfigTypeEnum type;

    @Label("分组标题")
    public String groupTitle;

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

    public String getTaskText() {
        return taskText;
    } 

    public void setTaskText(String taskText) {
        this.taskText = taskText; 
    } 

    public String getTaskCode() {
        return taskCode;
    } 

    public void setTaskCode(String taskCode) {
        this.taskCode = taskCode; 
    } 

    public TaskStatusEnum getStatus() {
        return status;
    } 

    public void setStatus(TaskStatusEnum status) {
        this.status = status; 
    } 

    public Long getSortOrder() {
        return sortOrder;
    } 

    public void setSortOrder(Long sortOrder) {
        this.sortOrder = sortOrder; 
    } 

    public ConfigTypeEnum getType() {
        return type;
    } 

    public void setType(ConfigTypeEnum type) {
        this.type = type; 
    } 

    public String getGroupTitle() {
        return groupTitle;
    } 

    public void setGroupTitle(String groupTitle) {
        this.groupTitle = groupTitle; 
    } 

}
