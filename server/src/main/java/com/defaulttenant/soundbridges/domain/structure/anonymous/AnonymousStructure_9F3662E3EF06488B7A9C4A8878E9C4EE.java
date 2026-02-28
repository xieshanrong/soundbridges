package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.LCAPDataPermission; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE {

    public LCAPDataPermission lCAPDataPermission;

    public LCAPDataPermission getLCAPDataPermission() {
        return lCAPDataPermission;
    } 

    public void setLCAPDataPermission(LCAPDataPermission lCAPDataPermission) {
        this.lCAPDataPermission = lCAPDataPermission; 
    } 

}
