package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.annotation.Label; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class LCAPGetResourceResultStructure {

    @Label("资源名称")
    public String resourceValue;

    @Label("资源类型")
    public String resourceType;

    public String getResourceValue() {
        return resourceValue;
    } 

    public void setResourceValue(String resourceValue) {
        this.resourceValue = resourceValue; 
    } 

    public String getResourceType() {
        return resourceType;
    } 

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType; 
    } 

}
