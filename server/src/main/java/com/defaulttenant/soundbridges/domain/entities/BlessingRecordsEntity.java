package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.ShareStatusEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class BlessingRecordsEntity {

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

    @Label("模板ID")
    public Long templateId;

    @Label("用户录音ID")
    public String audioId;

    @Label("合成后的祝福音频URL")
    public String audioBlessingUrl;

    @Label("生成的H5页面链接")
    public String h5Url;

    @Label("是否已分享")
    public ShareStatusEnum hasShared = ShareStatusEnum.FIELD_0;

    @Label("分享后被打开次数（不去重）")
    public Long openCount;

    @Label("是否已发奖励金")
    public Boolean hasRewarded = false;

    @Label("H5页面过期时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime expiredTime;

    @Label("用户昵称")
    public String nickName;

    @Label("是否失效")
    public Boolean hasExpired = false;

    @Label("脱敏手机号码")
    public String densePhone;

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

    public Long getTemplateId() {
        return templateId;
    } 

    public void setTemplateId(Long templateId) {
        this.templateId = templateId; 
    } 

    public String getAudioId() {
        return audioId;
    } 

    public void setAudioId(String audioId) {
        this.audioId = audioId; 
    } 

    public String getAudioBlessingUrl() {
        return audioBlessingUrl;
    } 

    public void setAudioBlessingUrl(String audioBlessingUrl) {
        this.audioBlessingUrl = audioBlessingUrl; 
    } 

    public String getH5Url() {
        return h5Url;
    } 

    public void setH5Url(String h5Url) {
        this.h5Url = h5Url; 
    } 

    public ShareStatusEnum getHasShared() {
        return hasShared;
    } 

    public void setHasShared(ShareStatusEnum hasShared) {
        this.hasShared = hasShared; 
    } 

    public Long getOpenCount() {
        return openCount;
    } 

    public void setOpenCount(Long openCount) {
        this.openCount = openCount; 
    } 

    public Boolean getHasRewarded() {
        return hasRewarded;
    } 

    public void setHasRewarded(Boolean hasRewarded) {
        this.hasRewarded = hasRewarded; 
    } 

    public ZonedDateTime getExpiredTime() {
        return expiredTime;
    } 

    public void setExpiredTime(ZonedDateTime expiredTime) {
        this.expiredTime = expiredTime; 
    } 

    public String getNickName() {
        return nickName;
    } 

    public void setNickName(String nickName) {
        this.nickName = nickName; 
    } 

    public Boolean getHasExpired() {
        return hasExpired;
    } 

    public void setHasExpired(Boolean hasExpired) {
        this.hasExpired = hasExpired; 
    } 

    public String getDensePhone() {
        return densePhone;
    } 

    public void setDensePhone(String densePhone) {
        this.densePhone = densePhone; 
    } 

}
