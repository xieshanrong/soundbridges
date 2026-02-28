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
public class MiddleCallRecordsEntity {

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

    @Label("号码a")
    public String numA;

    @Label("号码b")
    public String numB;

    @Label("中间号")
    public String numX;

    @Label("备注")
    public String remarks;

    @Label("模型id")
    public String modelId;

    @Label("唯一id")
    public String callId;

    @Label("振铃时间")
    public String ringingTime;

    @Label("摘机时间")
    public String pickUpTime;

    @Label("挂机时间")
    public String hangUpTime;

    @Label("通话事件")
    public String callEvent;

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

    public String getNumA() {
        return numA;
    } 

    public void setNumA(String numA) {
        this.numA = numA; 
    } 

    public String getNumB() {
        return numB;
    } 

    public void setNumB(String numB) {
        this.numB = numB; 
    } 

    public String getNumX() {
        return numX;
    } 

    public void setNumX(String numX) {
        this.numX = numX; 
    } 

    public String getRemarks() {
        return remarks;
    } 

    public void setRemarks(String remarks) {
        this.remarks = remarks; 
    } 

    public String getModelId() {
        return modelId;
    } 

    public void setModelId(String modelId) {
        this.modelId = modelId; 
    } 

    public String getCallId() {
        return callId;
    } 

    public void setCallId(String callId) {
        this.callId = callId; 
    } 

    public String getRingingTime() {
        return ringingTime;
    } 

    public void setRingingTime(String ringingTime) {
        this.ringingTime = ringingTime; 
    } 

    public String getPickUpTime() {
        return pickUpTime;
    } 

    public void setPickUpTime(String pickUpTime) {
        this.pickUpTime = pickUpTime; 
    } 

    public String getHangUpTime() {
        return hangUpTime;
    } 

    public void setHangUpTime(String hangUpTime) {
        this.hangUpTime = hangUpTime; 
    } 

    public String getCallEvent() {
        return callEvent;
    } 

    public void setCallEvent(String callEvent) {
        this.callEvent = callEvent; 
    } 

}
