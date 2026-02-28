package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.math.BigDecimal; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_50BD4ABEFC50B2E9F29E486DDB8C03D5 {

    public Long materialDetailId;

    public Long categoryId;

    public String content;

    public Long materialRecordFrequencyId;

    public Long frequency;

    public String userId;

    public Long recordDuration;

    public String reread;

    public ZonedDateTime updatedTime;

    public BigDecimal highestScore;

    public String pinyin;

    public ZonedDateTime updated_timeupdated_time;

    public Long getMaterialDetailId() {
        return materialDetailId;
    } 

    public void setMaterialDetailId(Long materialDetailId) {
        this.materialDetailId = materialDetailId; 
    } 

    public Long getCategoryId() {
        return categoryId;
    } 

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId; 
    } 

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

    public Long getMaterialRecordFrequencyId() {
        return materialRecordFrequencyId;
    } 

    public void setMaterialRecordFrequencyId(Long materialRecordFrequencyId) {
        this.materialRecordFrequencyId = materialRecordFrequencyId; 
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

    public Long getRecordDuration() {
        return recordDuration;
    } 

    public void setRecordDuration(Long recordDuration) {
        this.recordDuration = recordDuration; 
    } 

    public String getReread() {
        return reread;
    } 

    public void setReread(String reread) {
        this.reread = reread; 
    } 

    public ZonedDateTime getUpdatedTime() {
        return updatedTime;
    } 

    public void setUpdatedTime(ZonedDateTime updatedTime) {
        this.updatedTime = updatedTime; 
    } 

    public BigDecimal getHighestScore() {
        return highestScore;
    } 

    public void setHighestScore(BigDecimal highestScore) {
        this.highestScore = highestScore; 
    } 

    public String getPinyin() {
        return pinyin;
    } 

    public void setPinyin(String pinyin) {
        this.pinyin = pinyin; 
    } 

    public ZonedDateTime getUpdated_timeupdated_time() {
        return updated_timeupdated_time;
    } 

    public void setUpdated_timeupdated_time(ZonedDateTime updated_timeupdated_time) {
        this.updated_timeupdated_time = updated_timeupdated_time; 
    } 

}
