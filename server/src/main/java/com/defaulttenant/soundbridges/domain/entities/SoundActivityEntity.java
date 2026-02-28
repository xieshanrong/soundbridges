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
public class SoundActivityEntity {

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

    @Label("活动标题")
    public String title;

    @Label("副标题")
    public String subtitle;

    @Label("活动时间文本")
    public String timeText;

    @Label("活动开始时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime startTime;

    @Label("活动结束时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime endTime;

    @Label("提示富文本")
    public String promptRichText;

    @Label("活动状态")
    public TaskStatusEnum status = TaskStatusEnum.FIELD_0;

    @Label("活动结束时间文本")
    public String endTimeText;

    @Label("活动图片url")
    public String url;

    @Label("活动报名截止时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime registrationEndTime;

    @Label("活动报名开始时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime registrationStartTime;

    @Label("活动隐私协议")
    public String eventPrivacyPolicy;

    @Label("是否开启白名单，（1:启用，0:禁用）")
    public IsUseEnumEnum whitelistEnabled = IsUseEnumEnum.FIELD_0;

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

    public String getTitle() {
        return title;
    } 

    public void setTitle(String title) {
        this.title = title; 
    } 

    public String getSubtitle() {
        return subtitle;
    } 

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle; 
    } 

    public String getTimeText() {
        return timeText;
    } 

    public void setTimeText(String timeText) {
        this.timeText = timeText; 
    } 

    public ZonedDateTime getStartTime() {
        return startTime;
    } 

    public void setStartTime(ZonedDateTime startTime) {
        this.startTime = startTime; 
    } 

    public ZonedDateTime getEndTime() {
        return endTime;
    } 

    public void setEndTime(ZonedDateTime endTime) {
        this.endTime = endTime; 
    } 

    public String getPromptRichText() {
        return promptRichText;
    } 

    public void setPromptRichText(String promptRichText) {
        this.promptRichText = promptRichText; 
    } 

    public TaskStatusEnum getStatus() {
        return status;
    } 

    public void setStatus(TaskStatusEnum status) {
        this.status = status; 
    } 

    public String getEndTimeText() {
        return endTimeText;
    } 

    public void setEndTimeText(String endTimeText) {
        this.endTimeText = endTimeText; 
    } 

    public String getUrl() {
        return url;
    } 

    public void setUrl(String url) {
        this.url = url; 
    } 

    public ZonedDateTime getRegistrationEndTime() {
        return registrationEndTime;
    } 

    public void setRegistrationEndTime(ZonedDateTime registrationEndTime) {
        this.registrationEndTime = registrationEndTime; 
    } 

    public ZonedDateTime getRegistrationStartTime() {
        return registrationStartTime;
    } 

    public void setRegistrationStartTime(ZonedDateTime registrationStartTime) {
        this.registrationStartTime = registrationStartTime; 
    } 

    public String getEventPrivacyPolicy() {
        return eventPrivacyPolicy;
    } 

    public void setEventPrivacyPolicy(String eventPrivacyPolicy) {
        this.eventPrivacyPolicy = eventPrivacyPolicy; 
    } 

    public IsUseEnumEnum getWhitelistEnabled() {
        return whitelistEnabled;
    } 

    public void setWhitelistEnabled(IsUseEnumEnum whitelistEnabled) {
        this.whitelistEnabled = whitelistEnabled; 
    } 

}
