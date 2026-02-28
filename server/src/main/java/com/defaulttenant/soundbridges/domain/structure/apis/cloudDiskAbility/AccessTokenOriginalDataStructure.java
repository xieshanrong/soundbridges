package com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AccessTokenOriginalDataStructure {

    public String uuid;

    public String getUuid() {
        return uuid;
    } 

    public void setUuid(String uuid) {
        this.uuid = uuid; 
    } 

}
