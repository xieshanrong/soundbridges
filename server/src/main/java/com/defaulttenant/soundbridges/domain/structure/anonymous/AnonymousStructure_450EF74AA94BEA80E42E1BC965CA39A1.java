package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.ReceiveStatusEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.TaskProgressStatusEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_450EF74AA94BEA80E42E1BC965CA39A1 {

    public String cover1;

    public String materialName;

    public Long id;

    public String rewardAmount;

    public TaskProgressStatusEnum status;

    public ReceiveStatusEnum receiveStatus;

    public Long materialConfigId;

    public String getCover1() {
        return cover1;
    } 

    public void setCover1(String cover1) {
        this.cover1 = cover1; 
    } 

    public String getMaterialName() {
        return materialName;
    } 

    public void setMaterialName(String materialName) {
        this.materialName = materialName; 
    } 

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getRewardAmount() {
        return rewardAmount;
    } 

    public void setRewardAmount(String rewardAmount) {
        this.rewardAmount = rewardAmount; 
    } 

    public TaskProgressStatusEnum getStatus() {
        return status;
    } 

    public void setStatus(TaskProgressStatusEnum status) {
        this.status = status; 
    } 

    public ReceiveStatusEnum getReceiveStatus() {
        return receiveStatus;
    } 

    public void setReceiveStatus(ReceiveStatusEnum receiveStatus) {
        this.receiveStatus = receiveStatus; 
    } 

    public Long getMaterialConfigId() {
        return materialConfigId;
    } 

    public void setMaterialConfigId(Long materialConfigId) {
        this.materialConfigId = materialConfigId; 
    } 

}
