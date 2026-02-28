package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_9005ECF93EE5718CB9242E631086B05B {

    public AnonymousStructure_4D83B7F097387D74C3E739A08DCEB125 sessionContentAI;

    public AnonymousStructure_4D83B7F097387D74C3E739A08DCEB125 getSessionContentAI() {
        return sessionContentAI;
    } 

    public void setSessionContentAI(AnonymousStructure_4D83B7F097387D74C3E739A08DCEB125 sessionContentAI) {
        this.sessionContentAI = sessionContentAI; 
    } 

}
