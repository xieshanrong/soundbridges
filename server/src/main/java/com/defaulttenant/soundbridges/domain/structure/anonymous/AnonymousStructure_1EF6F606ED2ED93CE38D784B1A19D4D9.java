package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9 {

    public Long id;

    public String taskTitle;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getTaskTitle() {
        return taskTitle;
    } 

    public void setTaskTitle(String taskTitle) {
        this.taskTitle = taskTitle; 
    } 

}
