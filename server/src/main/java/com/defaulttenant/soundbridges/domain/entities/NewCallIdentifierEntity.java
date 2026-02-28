package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class NewCallIdentifierEntity {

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

    @Label("订购号")
    public String ph;

    @Label("唯一标识")
    public String callIdentifier;

    @Label("类型")
    public String party;

    @Label("音频流")
    public String audioAtreamUrl;

    @Label("对方手机号")
    public String otherPh;

    @Label("订购者翻译id")
    public String translateId;

    @Label("对方翻译ID")
    public String otherTranslateId;

    public String videoAppStreamUrl;

    public String audioAppStreamUrl;

    public String otherVideoAppStreamUrl;

    public String otherAudioAppStreamUrl;

    public String controlApplicationUrl;

    public String otherControlApplicationUrl;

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

    public String getPh() {
        return ph;
    } 

    public void setPh(String ph) {
        this.ph = ph; 
    } 

    public String getCallIdentifier() {
        return callIdentifier;
    } 

    public void setCallIdentifier(String callIdentifier) {
        this.callIdentifier = callIdentifier; 
    } 

    public String getParty() {
        return party;
    } 

    public void setParty(String party) {
        this.party = party; 
    } 

    public String getAudioAtreamUrl() {
        return audioAtreamUrl;
    } 

    public void setAudioAtreamUrl(String audioAtreamUrl) {
        this.audioAtreamUrl = audioAtreamUrl; 
    } 

    public String getOtherPh() {
        return otherPh;
    } 

    public void setOtherPh(String otherPh) {
        this.otherPh = otherPh; 
    } 

    public String getTranslateId() {
        return translateId;
    } 

    public void setTranslateId(String translateId) {
        this.translateId = translateId; 
    } 

    public String getOtherTranslateId() {
        return otherTranslateId;
    } 

    public void setOtherTranslateId(String otherTranslateId) {
        this.otherTranslateId = otherTranslateId; 
    } 

    public String getVideoAppStreamUrl() {
        return videoAppStreamUrl;
    } 

    public void setVideoAppStreamUrl(String videoAppStreamUrl) {
        this.videoAppStreamUrl = videoAppStreamUrl; 
    } 

    public String getAudioAppStreamUrl() {
        return audioAppStreamUrl;
    } 

    public void setAudioAppStreamUrl(String audioAppStreamUrl) {
        this.audioAppStreamUrl = audioAppStreamUrl; 
    } 

    public String getOtherVideoAppStreamUrl() {
        return otherVideoAppStreamUrl;
    } 

    public void setOtherVideoAppStreamUrl(String otherVideoAppStreamUrl) {
        this.otherVideoAppStreamUrl = otherVideoAppStreamUrl; 
    } 

    public String getOtherAudioAppStreamUrl() {
        return otherAudioAppStreamUrl;
    } 

    public void setOtherAudioAppStreamUrl(String otherAudioAppStreamUrl) {
        this.otherAudioAppStreamUrl = otherAudioAppStreamUrl; 
    } 

    public String getControlApplicationUrl() {
        return controlApplicationUrl;
    } 

    public void setControlApplicationUrl(String controlApplicationUrl) {
        this.controlApplicationUrl = controlApplicationUrl; 
    } 

    public String getOtherControlApplicationUrl() {
        return otherControlApplicationUrl;
    } 

    public void setOtherControlApplicationUrl(String otherControlApplicationUrl) {
        this.otherControlApplicationUrl = otherControlApplicationUrl; 
    } 

}
