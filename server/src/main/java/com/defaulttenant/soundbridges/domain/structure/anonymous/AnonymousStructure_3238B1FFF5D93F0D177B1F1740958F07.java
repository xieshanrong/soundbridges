package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_3238B1FFF5D93F0D177B1F1740958F07 {

    public Long id;

    public String userid;

    public String denseNumber;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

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
