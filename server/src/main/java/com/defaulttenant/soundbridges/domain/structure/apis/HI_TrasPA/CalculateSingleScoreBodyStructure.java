package com.defaulttenant.soundbridges.domain.structure.apis.HI_TrasPA; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonProperty; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class CalculateSingleScoreBodyStructure {

    @JsonProperty("response")
    public String response1;

    public String label;

    public String getResponse1() {
        return response1;
    } 

    public void setResponse1(String response1) {
        this.response1 = response1; 
    } 

    public String getLabel() {
        return label;
    } 

    public void setLabel(String label) {
        this.label = label; 
    } 

}
