package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class TaskCompletionRewardNewCustomizeControllerDto {

    public String materialConfigId;

    public String userId;

    public String isrId;

    public Long taskId;

    public String getMaterialConfigId() {
        return materialConfigId;
    } 

    public void setMaterialConfigId(String materialConfigId) {
        this.materialConfigId = materialConfigId; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public String getIsrId() {
        return isrId;
    } 

    public void setIsrId(String isrId) {
        this.isrId = isrId; 
    } 

    public Long getTaskId() {
        return taskId;
    } 

    public void setTaskId(Long taskId) {
        this.taskId = taskId; 
    } 

}
