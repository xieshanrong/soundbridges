package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_83F9255884B17045204AE9CC73E57DD2 {

    public AnonymousStructure_AC74223620DB7B336565C62D383911BB selfDirectedPracticeConfig;

    public AnonymousStructure_AC74223620DB7B336565C62D383911BB getSelfDirectedPracticeConfig() {
        return selfDirectedPracticeConfig;
    } 

    public void setSelfDirectedPracticeConfig(AnonymousStructure_AC74223620DB7B336565C62D383911BB selfDirectedPracticeConfig) {
        this.selfDirectedPracticeConfig = selfDirectedPracticeConfig; 
    } 

}
