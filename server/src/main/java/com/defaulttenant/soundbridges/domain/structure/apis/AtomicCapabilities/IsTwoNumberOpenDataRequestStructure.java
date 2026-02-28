package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class IsTwoNumberOpenDataRequestStructure {

    public IsTwoNumberServArgsStructure servArgs;

    public IsTwoNumberServArgsStructure getServArgs() {
        return servArgs;
    } 

    public void setServArgs(IsTwoNumberServArgsStructure servArgs) {
        this.servArgs = servArgs; 
    } 

}
