package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.entities.SessionContentEntity; 
import com.defaulttenant.soundbridges.domain.entities.SingleSessionMappingEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C {

    public SessionContentEntity sessionContent;

    public SingleSessionMappingEntity singleSessionMapping;

    public LCAPUser lCAPUser;

    public SessionContentEntity getSessionContent() {
        return sessionContent;
    } 

    public void setSessionContent(SessionContentEntity sessionContent) {
        this.sessionContent = sessionContent; 
    } 

    public SingleSessionMappingEntity getSingleSessionMapping() {
        return singleSessionMapping;
    } 

    public void setSingleSessionMapping(SingleSessionMappingEntity singleSessionMapping) {
        this.singleSessionMapping = singleSessionMapping; 
    } 

    public LCAPUser getLCAPUser() {
        return lCAPUser;
    } 

    public void setLCAPUser(LCAPUser lCAPUser) {
        this.lCAPUser = lCAPUser; 
    } 

}
