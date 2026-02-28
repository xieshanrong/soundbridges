package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.ContentTypeEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class SessionContentEntity {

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

    @Label("内容")
    public String content;

    @Label("消息类型")
    public ContentTypeEnumEnum type;

    @Label("媒体文件")
    public String mediaUrl;

    @Label("是否当前用户")
    public Boolean isUser;

    @Label("时间")
    public String duration;

    @Label("编辑过的文字")
    public String editedText;

    @Label("文件大小")
    public String size;

    @Label("主题")
    public String title;

    @Label("文字转语音")
    public String audioUUid;

    @Label("操作类型")
    public String operationType;

    @Label("会话id")
    public Long sessionId;

    @Label("用户id")
    public String userId;

    @Label("用户模型id")
    public String modalId;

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

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

    public ContentTypeEnumEnum getType() {
        return type;
    } 

    public void setType(ContentTypeEnumEnum type) {
        this.type = type; 
    } 

    public String getMediaUrl() {
        return mediaUrl;
    } 

    public void setMediaUrl(String mediaUrl) {
        this.mediaUrl = mediaUrl; 
    } 

    public Boolean getIsUser() {
        return isUser;
    } 

    public void setIsUser(Boolean isUser) {
        this.isUser = isUser; 
    } 

    public String getDuration() {
        return duration;
    } 

    public void setDuration(String duration) {
        this.duration = duration; 
    } 

    public String getEditedText() {
        return editedText;
    } 

    public void setEditedText(String editedText) {
        this.editedText = editedText; 
    } 

    public String getSize() {
        return size;
    } 

    public void setSize(String size) {
        this.size = size; 
    } 

    public String getTitle() {
        return title;
    } 

    public void setTitle(String title) {
        this.title = title; 
    } 

    public String getAudioUUid() {
        return audioUUid;
    } 

    public void setAudioUUid(String audioUUid) {
        this.audioUUid = audioUUid; 
    } 

    public String getOperationType() {
        return operationType;
    } 

    public void setOperationType(String operationType) {
        this.operationType = operationType; 
    } 

    public Long getSessionId() {
        return sessionId;
    } 

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public String getModalId() {
        return modalId;
    } 

    public void setModalId(String modalId) {
        this.modalId = modalId; 
    } 

}
