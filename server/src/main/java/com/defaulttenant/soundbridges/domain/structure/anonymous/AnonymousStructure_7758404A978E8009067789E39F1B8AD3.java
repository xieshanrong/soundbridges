package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.domain.entities.SessionContentAIEntity; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_7758404A978E8009067789E39F1B8AD3 {

    public SessionContentAIEntity sessionContentAI;

    public SessionContentAIEntity getSessionContentAI() {
        return sessionContentAI;
    } 

    public void setSessionContentAI(SessionContentAIEntity sessionContentAI) {
        this.sessionContentAI = sessionContentAI; 
    } 

}
