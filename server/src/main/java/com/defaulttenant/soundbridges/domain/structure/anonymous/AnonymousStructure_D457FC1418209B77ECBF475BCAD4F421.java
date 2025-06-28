package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.domain.entities.SelfDirectedPracticeConfigEntity; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421 {

    public SelfDirectedPracticeConfigEntity selfDirectedPracticeConfig;

    public SelfDirectedPracticeConfigEntity getSelfDirectedPracticeConfig() {
        return selfDirectedPracticeConfig;
    } 

    public void setSelfDirectedPracticeConfig(SelfDirectedPracticeConfigEntity selfDirectedPracticeConfig) {
        this.selfDirectedPracticeConfig = selfDirectedPracticeConfig; 
    } 

}
