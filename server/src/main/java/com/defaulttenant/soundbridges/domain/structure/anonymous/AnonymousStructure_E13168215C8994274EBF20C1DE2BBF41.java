package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.entities.SessionContentAIEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41 {

    public SessionContentAIEntity sessionContentAI;

    public LCAPUser lCAPUser;

    public SessionContentAIEntity getSessionContentAI() {
        return sessionContentAI;
    } 

    public void setSessionContentAI(SessionContentAIEntity sessionContentAI) {
        this.sessionContentAI = sessionContentAI; 
    } 

    public LCAPUser getLCAPUser() {
        return lCAPUser;
    } 

    public void setLCAPUser(LCAPUser lCAPUser) {
        this.lCAPUser = lCAPUser; 
    } 

}
