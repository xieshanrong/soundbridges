package com.defaulttenant.soundbridges.domain.structure.apis.disabledPersonsFederation; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfGetVerifyStructure {

    public Boolean special;

    public String attach = "";

    public Boolean getSpecial() {
        return special;
    } 

    public void setSpecial(Boolean special) {
        this.special = special; 
    } 

    public String getAttach() {
        return attach;
    } 

    public void setAttach(String attach) {
        this.attach = attach; 
    } 

}
