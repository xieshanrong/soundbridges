package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.TaskProgressStatusEnum; 

public class CreateUserSubtaskCustomizeControllerDto {

    public String materialId;

    public Long taskId;

    public TaskProgressStatusEnum status;

    public String getMaterialId() {
        return materialId;
    } 

    public void setMaterialId(String materialId) {
        this.materialId = materialId; 
    } 

    public Long getTaskId() {
        return taskId;
    } 

    public void setTaskId(Long taskId) {
        this.taskId = taskId; 
    } 

    public TaskProgressStatusEnum getStatus() {
        return status;
    } 

    public void setStatus(TaskProgressStatusEnum status) {
        this.status = status; 
    } 

}
