package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_6B876D3C3EF95183DA74D01AD20F8656 {

    public AnonymousStructure_F7E51AC186A3E5291EAAD6CD2BDD8732 selfDirectedPracticeConfig;

    public AnonymousStructure_F7E51AC186A3E5291EAAD6CD2BDD8732 getSelfDirectedPracticeConfig() {
        return selfDirectedPracticeConfig;
    } 

    public void setSelfDirectedPracticeConfig(AnonymousStructure_F7E51AC186A3E5291EAAD6CD2BDD8732 selfDirectedPracticeConfig) {
        this.selfDirectedPracticeConfig = selfDirectedPracticeConfig; 
    } 

}
