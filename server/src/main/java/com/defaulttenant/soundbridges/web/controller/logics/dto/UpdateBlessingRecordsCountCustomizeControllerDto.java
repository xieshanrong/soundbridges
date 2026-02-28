package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class UpdateBlessingRecordsCountCustomizeControllerDto {

    public String type;

    public Long taskId;

    public Long blessingRecordId;

    public String getType() {
        return type;
    } 

    public void setType(String type) {
        this.type = type; 
    } 

    public Long getTaskId() {
        return taskId;
    } 

    public void setTaskId(Long taskId) {
        this.taskId = taskId; 
    } 

    public Long getBlessingRecordId() {
        return blessingRecordId;
    } 

    public void setBlessingRecordId(Long blessingRecordId) {
        this.blessingRecordId = blessingRecordId; 
    } 

}
