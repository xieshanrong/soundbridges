package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_8204A5604FF5F60A0FA405EF1FFC2BE9 {

    public String taskTitle;

    public Long total;

    public Long taskId;

    public Long sortOrder;

    public String taskStatus;

    public String getTaskTitle() {
        return taskTitle;
    } 

    public void setTaskTitle(String taskTitle) {
        this.taskTitle = taskTitle; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

    public Long getTaskId() {
        return taskId;
    } 

    public void setTaskId(Long taskId) {
        this.taskId = taskId; 
    } 

    public Long getSortOrder() {
        return sortOrder;
    } 

    public void setSortOrder(Long sortOrder) {
        this.sortOrder = sortOrder; 
    } 

    public String getTaskStatus() {
        return taskStatus;
    } 

    public void setTaskStatus(String taskStatus) {
        this.taskStatus = taskStatus; 
    } 

}
