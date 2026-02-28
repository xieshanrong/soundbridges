package com.defaulttenant.soundbridges.domain.structure.apis.AudioReport; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonProperty; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class Report_vowel_inforStructure {

    public String initial;

    @JsonProperty("final")
    public String final1;

    public String getInitial() {
        return initial;
    } 

    public void setInitial(String initial) {
        this.initial = initial; 
    } 

    public String getFinal1() {
        return final1;
    } 

    public void setFinal1(String final1) {
        this.final1 = final1; 
    } 

}
