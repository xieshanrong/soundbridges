package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SelfDirectedPracticeConfigEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_B64BD634914AA4A9A5A1160167087986 {

    public SelfDirectedPracticeConfigEntity selfDirectedPracticeConfig;

    public SelfDirectedPracticeConfigEntity getSelfDirectedPracticeConfig() {
        return selfDirectedPracticeConfig;
    } 

    public void setSelfDirectedPracticeConfig(SelfDirectedPracticeConfigEntity selfDirectedPracticeConfig) {
        this.selfDirectedPracticeConfig = selfDirectedPracticeConfig; 
    } 

}
