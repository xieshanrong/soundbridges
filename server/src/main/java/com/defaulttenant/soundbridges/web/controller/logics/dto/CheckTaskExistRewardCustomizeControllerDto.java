package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class CheckTaskExistRewardCustomizeControllerDto {

    public String materialConfigId;

    public String userId;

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

    public Long getTaskId() {
        return taskId;
    } 

    public void setTaskId(Long taskId) {
        this.taskId = taskId; 
    } 

}
