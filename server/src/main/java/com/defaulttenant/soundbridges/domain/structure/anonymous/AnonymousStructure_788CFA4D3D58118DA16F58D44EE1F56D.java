package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_788CFA4D3D58118DA16F58D44EE1F56D {

    public String userid;

    public String denseNumber;

    public String getUserid() {
        return userid;
    } 

    public void setUserid(String userid) {
        this.userid = userid; 
    } 

    public String getDenseNumber() {
        return denseNumber;
    } 

    public void setDenseNumber(String denseNumber) {
        this.denseNumber = denseNumber; 
    } 

}
