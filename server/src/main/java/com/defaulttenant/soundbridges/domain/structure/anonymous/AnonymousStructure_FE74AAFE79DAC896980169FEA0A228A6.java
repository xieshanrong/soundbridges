package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_FE74AAFE79DAC896980169FEA0A228A6 {

    public Long id;

    public Long taskId;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public Long getTaskId() {
        return taskId;
    } 

    public void setTaskId(Long taskId) {
        this.taskId = taskId; 
    } 

}
