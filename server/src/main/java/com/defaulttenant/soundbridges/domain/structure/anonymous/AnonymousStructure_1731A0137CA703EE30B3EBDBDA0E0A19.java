package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SessionContentAIEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_1731A0137CA703EE30B3EBDBDA0E0A19 {

    public SessionContentAIEntity sessionContentAI;

    public SessionContentAIEntity getSessionContentAI() {
        return sessionContentAI;
    } 

    public void setSessionContentAI(SessionContentAIEntity sessionContentAI) {
        this.sessionContentAI = sessionContentAI; 
    } 

}
