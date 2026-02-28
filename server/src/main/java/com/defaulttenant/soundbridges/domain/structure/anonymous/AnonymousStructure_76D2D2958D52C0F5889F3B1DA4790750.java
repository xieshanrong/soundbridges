package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_76D2D2958D52C0F5889F3B1DA4790750 {

    public String numA;

    public String numB;

    public String numX;

    public String callId;

    public String callStatus;

    public String totalTime;

    public String ringingTime;

    public String hangUpTime;

    public ZonedDateTime createdTime;

    public ZonedDateTime updatedTime;

    public String modelId;

    public String remarks;

    public Long id;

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

    public String getCallId() {
        return callId;
    } 

    public void setCallId(String callId) {
        this.callId = callId; 
    } 

    public String getCallStatus() {
        return callStatus;
    } 

    public void setCallStatus(String callStatus) {
        this.callStatus = callStatus; 
    } 

    public String getTotalTime() {
        return totalTime;
    } 

    public void setTotalTime(String totalTime) {
        this.totalTime = totalTime; 
    } 

    public String getRingingTime() {
        return ringingTime;
    } 

    public void setRingingTime(String ringingTime) {
        this.ringingTime = ringingTime; 
    } 

    public String getHangUpTime() {
        return hangUpTime;
    } 

    public void setHangUpTime(String hangUpTime) {
        this.hangUpTime = hangUpTime; 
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

    public String getModelId() {
        return modelId;
    } 

    public void setModelId(String modelId) {
        this.modelId = modelId; 
    } 

    public String getRemarks() {
        return remarks;
    } 

    public void setRemarks(String remarks) {
        this.remarks = remarks; 
    } 

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

}
