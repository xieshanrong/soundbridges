package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.DisconnectEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.ExpiredEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.ShareEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class QrCodeShareEntity {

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

    @Label("会话id")
    public String sessionId;

    @Label("是否分享")
    public ShareEnumEnum isShare;

    @Label("分享地址")
    public String shareUrl;

    @Label("分享人是否断开")
    public DisconnectEnumEnum isDisconnect;

    @Label("是否过期")
    public ExpiredEnumEnum isEexpired;

    @Label("用户id")
    public String uuid;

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

    public String getSessionId() {
        return sessionId;
    } 

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId; 
    } 

    public ShareEnumEnum getIsShare() {
        return isShare;
    } 

    public void setIsShare(ShareEnumEnum isShare) {
        this.isShare = isShare; 
    } 

    public String getShareUrl() {
        return shareUrl;
    } 

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl; 
    } 

    public DisconnectEnumEnum getIsDisconnect() {
        return isDisconnect;
    } 

    public void setIsDisconnect(DisconnectEnumEnum isDisconnect) {
        this.isDisconnect = isDisconnect; 
    } 

    public ExpiredEnumEnum getIsEexpired() {
        return isEexpired;
    } 

    public void setIsEexpired(ExpiredEnumEnum isEexpired) {
        this.isEexpired = isEexpired; 
    } 

    public String getUuid() {
        return uuid;
    } 

    public void setUuid(String uuid) {
        this.uuid = uuid; 
    } 

}
