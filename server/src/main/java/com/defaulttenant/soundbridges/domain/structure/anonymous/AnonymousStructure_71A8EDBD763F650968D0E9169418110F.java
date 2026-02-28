package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.ReceiveStatusEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_71A8EDBD763F650968D0E9169418110F {

    public Long id;

    public String userId;

    public Long taskId;

    public ReceiveStatusEnum receiveStatus;

    public String materialConfigId;

    public Long irId;

    public String raTaskId;

    public String raMaterialConfigId;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public Long getTaskId() {
        return taskId;
    } 

    public void setTaskId(Long taskId) {
        this.taskId = taskId; 
    } 

    public ReceiveStatusEnum getReceiveStatus() {
        return receiveStatus;
    } 

    public void setReceiveStatus(ReceiveStatusEnum receiveStatus) {
        this.receiveStatus = receiveStatus; 
    } 

    public String getMaterialConfigId() {
        return materialConfigId;
    } 

    public void setMaterialConfigId(String materialConfigId) {
        this.materialConfigId = materialConfigId; 
    } 

    public Long getIrId() {
        return irId;
    } 

    public void setIrId(Long irId) {
        this.irId = irId; 
    } 

    public String getRaTaskId() {
        return raTaskId;
    } 

    public void setRaTaskId(String raTaskId) {
        this.raTaskId = raTaskId; 
    } 

    public String getRaMaterialConfigId() {
        return raMaterialConfigId;
    } 

    public void setRaMaterialConfigId(String raMaterialConfigId) {
        this.raMaterialConfigId = raMaterialConfigId; 
    } 

}
