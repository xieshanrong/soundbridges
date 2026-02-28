package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.IsUseEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.LocalDate; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UserModelSetEntity {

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

    @Label("用户id")
    public String userId;

    @Label("模型名称")
    public String modelName;

    @Label("模型id")
    public String modelId;

    @Label("是否使用")
    public IsUseEnumEnum isUse = IsUseEnumEnum.FIELD_1;

    @Label("训练数据量")
    public Long trainingDataVolume;

    @Label("训练模型")
    public String trainingModel;

    @Label("是否已查看训练结果")
    public Boolean viewed;

    @Label("准确率")
    public String accuracyRate;

    @Label("训练开始时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.LOCAL_DATE_FORMAT)
    public LocalDate startTime;

    @Label("任务id")
    public String taskId;

    @Label("类型")
    public String type;

    @Label("是否个人模型")
    public Boolean isPersonalModel;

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

    public String getModelName() {
        return modelName;
    } 

    public void setModelName(String modelName) {
        this.modelName = modelName; 
    } 

    public String getModelId() {
        return modelId;
    } 

    public void setModelId(String modelId) {
        this.modelId = modelId; 
    } 

    public IsUseEnumEnum getIsUse() {
        return isUse;
    } 

    public void setIsUse(IsUseEnumEnum isUse) {
        this.isUse = isUse; 
    } 

    public Long getTrainingDataVolume() {
        return trainingDataVolume;
    } 

    public void setTrainingDataVolume(Long trainingDataVolume) {
        this.trainingDataVolume = trainingDataVolume; 
    } 

    public String getTrainingModel() {
        return trainingModel;
    } 

    public void setTrainingModel(String trainingModel) {
        this.trainingModel = trainingModel; 
    } 

    public Boolean getViewed() {
        return viewed;
    } 

    public void setViewed(Boolean viewed) {
        this.viewed = viewed; 
    } 

    public String getAccuracyRate() {
        return accuracyRate;
    } 

    public void setAccuracyRate(String accuracyRate) {
        this.accuracyRate = accuracyRate; 
    } 

    public LocalDate getStartTime() {
        return startTime;
    } 

    public void setStartTime(LocalDate startTime) {
        this.startTime = startTime; 
    } 

    public String getTaskId() {
        return taskId;
    } 

    public void setTaskId(String taskId) {
        this.taskId = taskId; 
    } 

    public String getType() {
        return type;
    } 

    public void setType(String type) {
        this.type = type; 
    } 

    public Boolean getIsPersonalModel() {
        return isPersonalModel;
    } 

    public void setIsPersonalModel(Boolean isPersonalModel) {
        this.isPersonalModel = isPersonalModel; 
    } 

}
