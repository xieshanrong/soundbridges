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
public class CallRecordsEntity {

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

    @Label("0: a为听障, 1: b为听障")
    public Long listener = 0L;

    @Label("呼叫ID，呼叫唯一标识")
    public String callId;

    @Label("是否收到添加")
    public Long isAdd = 0L;

    @Label("中间号X")
    public String numX;

    @Label("模型id")
    public String modelId;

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

    public Long getListener() {
        return listener;
    } 

    public void setListener(Long listener) {
        this.listener = listener; 
    } 

    public String getCallId() {
        return callId;
    } 

    public void setCallId(String callId) {
        this.callId = callId; 
    } 

    public Long getIsAdd() {
        return isAdd;
    } 

    public void setIsAdd(Long isAdd) {
        this.isAdd = isAdd; 
    } 

    public String getNumX() {
        return numX;
    } 

    public void setNumX(String numX) {
        this.numX = numX; 
    } 

    public String getModelId() {
        return modelId;
    } 

    public void setModelId(String modelId) {
        this.modelId = modelId; 
    } 

}
