package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.math.BigDecimal; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class MaterialRecordFrequencyEntity {

    @Label("主键")
    @NotNull
    public Long id;

    @Label("创建者")
    public String createdBy;

    @Label("创建时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime createdTime;

    @Label("更新时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime updatedTime;

    @Label("内容id")
    public Long materialId;

    @Label("次数")
    public Long frequency;

    @Label("用户id")
    public String userId;

    @Label("更新者")
    public String updatedBy;

    @Label("录制时长")
    public Long recordDuration = 0L;

    @Label("小说Id")
    public Long targetId;

    @Label("当前人当前材料句子最高分数-需要跟新维护")
    public BigDecimal highestScore;

    @Label("最新文件名")
    public String filename;

    @Label("最新评分状态")
    public String scoreStatus;

    @Label("最新实际识别文本")
    public String recognizedText;

    @Label("最新视频跟读-文件上传材料记录id")
    public Long readRecordId;

    @Label("重读  null/0为首次；1：重读；2：非重读")
    @NotNull
    public String reread = "0";

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getCreatedBy() {
        return createdBy;
    } 

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy; 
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

    public Long getMaterialId() {
        return materialId;
    } 

    public void setMaterialId(Long materialId) {
        this.materialId = materialId; 
    } 

    public Long getFrequency() {
        return frequency;
    } 

    public void setFrequency(Long frequency) {
        this.frequency = frequency; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public String getUpdatedBy() {
        return updatedBy;
    } 

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy; 
    } 

    public Long getRecordDuration() {
        return recordDuration;
    } 

    public void setRecordDuration(Long recordDuration) {
        this.recordDuration = recordDuration; 
    } 

    public Long getTargetId() {
        return targetId;
    } 

    public void setTargetId(Long targetId) {
        this.targetId = targetId; 
    } 

    public BigDecimal getHighestScore() {
        return highestScore;
    } 

    public void setHighestScore(BigDecimal highestScore) {
        this.highestScore = highestScore; 
    } 

    public String getFilename() {
        return filename;
    } 

    public void setFilename(String filename) {
        this.filename = filename; 
    } 

    public String getScoreStatus() {
        return scoreStatus;
    } 

    public void setScoreStatus(String scoreStatus) {
        this.scoreStatus = scoreStatus; 
    } 

    public String getRecognizedText() {
        return recognizedText;
    } 

    public void setRecognizedText(String recognizedText) {
        this.recognizedText = recognizedText; 
    } 

    public Long getReadRecordId() {
        return readRecordId;
    } 

    public void setReadRecordId(Long readRecordId) {
        this.readRecordId = readRecordId; 
    } 

    public String getReread() {
        return reread;
    } 

    public void setReread(String reread) {
        this.reread = reread; 
    } 

}
