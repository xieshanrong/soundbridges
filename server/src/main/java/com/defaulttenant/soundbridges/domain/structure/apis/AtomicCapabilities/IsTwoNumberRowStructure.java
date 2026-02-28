package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class IsTwoNumberRowStructure {

    public String name;

    public IsTwoNumberAttrListStructure attrList;

    public String getName() {
        return name;
    } 

    public void setName(String name) {
        this.name = name; 
    } 

    public IsTwoNumberAttrListStructure getAttrList() {
        return attrList;
    } 

    public void setAttrList(IsTwoNumberAttrListStructure attrList) {
        this.attrList = attrList; 
    } 

}
