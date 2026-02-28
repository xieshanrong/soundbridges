package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_39B12C31946D152C84359EF9FC05624D {

    public AnonymousStructure_F41860F27DE2E41501FC2559A39EA308 selfDirectedPracticeConfig;

    public AnonymousStructure_F41860F27DE2E41501FC2559A39EA308 getSelfDirectedPracticeConfig() {
        return selfDirectedPracticeConfig;
    } 

    public void setSelfDirectedPracticeConfig(AnonymousStructure_F41860F27DE2E41501FC2559A39EA308 selfDirectedPracticeConfig) {
        this.selfDirectedPracticeConfig = selfDirectedPracticeConfig; 
    } 

}
