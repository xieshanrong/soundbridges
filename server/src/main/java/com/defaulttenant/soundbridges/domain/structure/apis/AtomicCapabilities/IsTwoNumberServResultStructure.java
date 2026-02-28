package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class IsTwoNumberServResultStructure {

    public IsTwoNumberRowStructure row;

    public IsTwoNumberRowStructure getRow() {
        return row;
    } 

    public void setRow(IsTwoNumberRowStructure row) {
        this.row = row; 
    } 

}
