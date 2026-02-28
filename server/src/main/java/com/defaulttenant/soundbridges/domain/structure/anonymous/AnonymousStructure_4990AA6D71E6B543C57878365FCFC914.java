package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_4990AA6D71E6B543C57878365FCFC914 {

    public AnonymousStructure_99F30D8C7176DAE95894A4AC499E93A2 sessionContentAI;

    public AnonymousStructure_99F30D8C7176DAE95894A4AC499E93A2 getSessionContentAI() {
        return sessionContentAI;
    } 

    public void setSessionContentAI(AnonymousStructure_99F30D8C7176DAE95894A4AC499E93A2 sessionContentAI) {
        this.sessionContentAI = sessionContentAI; 
    } 

}
