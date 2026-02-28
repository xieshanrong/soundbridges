package com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class QueryModelsBodyStructure {

    public String msisdn;

    public String getMsisdn() {
        return msisdn;
    } 

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn; 
    } 

}
