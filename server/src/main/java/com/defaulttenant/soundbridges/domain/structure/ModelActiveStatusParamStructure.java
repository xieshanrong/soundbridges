package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ModelActiveStatusParamStructure {

    @Label("模型id")
    public String modulId;

    public String getModulId() {
        return modulId;
    } 

    public void setModulId(String modulId) {
        this.modulId = modulId; 
    } 

}
