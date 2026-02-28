package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.TaskProgressStatusEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_178BC52E336BB043632C8EBDDA1C6710 {

    public Long id;

    public TaskProgressStatusEnum status;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public TaskProgressStatusEnum getStatus() {
        return status;
    } 

    public void setStatus(TaskProgressStatusEnum status) {
        this.status = status; 
    } 

}
