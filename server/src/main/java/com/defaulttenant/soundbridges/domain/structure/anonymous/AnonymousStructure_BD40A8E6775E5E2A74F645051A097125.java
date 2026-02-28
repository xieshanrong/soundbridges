package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.ReceiveStatusEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_BD40A8E6775E5E2A74F645051A097125 {

    public Long id;

    public Long amount;

    public ReceiveStatusEnum receiveStatus;

    public ZonedDateTime expireTime;

    public ZonedDateTime createdTime;

    public String name;

    public Long materialConfigId;

    public Long taskId;

    public String materialName;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public Long getAmount() {
        return amount;
    } 

    public void setAmount(Long amount) {
        this.amount = amount; 
    } 

    public ReceiveStatusEnum getReceiveStatus() {
        return receiveStatus;
    } 

    public void setReceiveStatus(ReceiveStatusEnum receiveStatus) {
        this.receiveStatus = receiveStatus; 
    } 

    public ZonedDateTime getExpireTime() {
        return expireTime;
    } 

    public void setExpireTime(ZonedDateTime expireTime) {
        this.expireTime = expireTime; 
    } 

    public ZonedDateTime getCreatedTime() {
        return createdTime;
    } 

    public void setCreatedTime(ZonedDateTime createdTime) {
        this.createdTime = createdTime; 
    } 

    public String getName() {
        return name;
    } 

    public void setName(String name) {
        this.name = name; 
    } 

    public Long getMaterialConfigId() {
        return materialConfigId;
    } 

    public void setMaterialConfigId(Long materialConfigId) {
        this.materialConfigId = materialConfigId; 
    } 

    public Long getTaskId() {
        return taskId;
    } 

    public void setTaskId(Long taskId) {
        this.taskId = taskId; 
    } 

    public String getMaterialName() {
        return materialName;
    } 

    public void setMaterialName(String materialName) {
        this.materialName = materialName; 
    } 

}
