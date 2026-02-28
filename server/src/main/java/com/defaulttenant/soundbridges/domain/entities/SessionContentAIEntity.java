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
public class SessionContentAIEntity {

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

    @Label("文件大小")
    public String size;

    @Label("用户id")
    public String userId;

    @Label("是否引导语")
    public Boolean isGuiding;

    @Label("引导语")
    public String guide;

    @Label("标准答案")
    public String answer;

    @Label("封面图")
    public String img;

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

    public String getSize() {
        return size;
    } 

    public void setSize(String size) {
        this.size = size; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public Boolean getIsGuiding() {
        return isGuiding;
    } 

    public void setIsGuiding(Boolean isGuiding) {
        this.isGuiding = isGuiding; 
    } 

    public String getGuide() {
        return guide;
    } 

    public void setGuide(String guide) {
        this.guide = guide; 
    } 

    public String getAnswer() {
        return answer;
    } 

    public void setAnswer(String answer) {
        this.answer = answer; 
    } 

    public String getImg() {
        return img;
    } 

    public void setImg(String img) {
        this.img = img; 
    } 

}
