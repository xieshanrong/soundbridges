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
public class FileUploadRecordEntity {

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
    public String userid;

    @Label("文件地址")
    public String fileUrl;

    @Label("文件内容")
    public String fileContent;

    @Label("内容ID")
    public String contentId;

    @Label("分数-模型返回的分数-每条的分数")
    public BigDecimal fraction;

    @Label("文件大小")
    public String fileSize;

    @Label("文件时长")
    public String fileDuration;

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

    public String getUserid() {
        return userid;
    } 

    public void setUserid(String userid) {
        this.userid = userid; 
    } 

    public String getFileUrl() {
        return fileUrl;
    } 

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl; 
    } 

    public String getFileContent() {
        return fileContent;
    } 

    public void setFileContent(String fileContent) {
        this.fileContent = fileContent; 
    } 

    public String getContentId() {
        return contentId;
    } 

    public void setContentId(String contentId) {
        this.contentId = contentId; 
    } 

    public BigDecimal getFraction() {
        return fraction;
    } 

    public void setFraction(BigDecimal fraction) {
        this.fraction = fraction; 
    } 

    public String getFileSize() {
        return fileSize;
    } 

    public void setFileSize(String fileSize) {
        this.fileSize = fileSize; 
    } 

    public String getFileDuration() {
        return fileDuration;
    } 

    public void setFileDuration(String fileDuration) {
        this.fileDuration = fileDuration; 
    } 

}
