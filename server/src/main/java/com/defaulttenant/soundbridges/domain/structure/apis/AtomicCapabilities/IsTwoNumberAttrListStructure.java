package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class IsTwoNumberAttrListStructure {

    public String value;

    public String isBilling;

    public String isValid;

    public String getValue() {
        return value;
    } 

    public void setValue(String value) {
        this.value = value; 
    } 

    public String getIsBilling() {
        return isBilling;
    } 

    public void setIsBilling(String isBilling) {
        this.isBilling = isBilling; 
    } 

    public String getIsValid() {
        return isValid;
    } 

    public void setIsValid(String isValid) {
        this.isValid = isValid; 
    } 

}
