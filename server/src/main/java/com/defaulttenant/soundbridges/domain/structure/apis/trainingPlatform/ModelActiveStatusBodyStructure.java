package com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ModelActiveStatusBodyStructure {

    public String moduleId;

    public String getModuleId() {
        return moduleId;
    } 

    public void setModuleId(String moduleId) {
        this.moduleId = moduleId; 
    } 

}
