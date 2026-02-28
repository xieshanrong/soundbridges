package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.math.BigDecimal; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_7C426F848C99F16B6AE600332D24A7E9 {

    public Long id;

    public Long frequency;

    public String userId;

    public Long recordDuration;

    public ZonedDateTime updatedTime;

    public BigDecimal highestScore;

    public String reread;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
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

    public String getReread() {
        return reread;
    } 

    public void setReread(String reread) {
        this.reread = reread; 
    } 

}
