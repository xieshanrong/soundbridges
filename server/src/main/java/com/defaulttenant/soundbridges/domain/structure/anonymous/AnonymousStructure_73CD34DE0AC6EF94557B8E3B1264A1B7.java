package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.SessionTypeEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_73CD34DE0AC6EF94557B8E3B1264A1B7 {

    public SessionTypeEnumEnum sessionType;

    public SessionTypeEnumEnum getSessionType() {
        return sessionType;
    } 

    public void setSessionType(SessionTypeEnumEnum sessionType) {
        this.sessionType = sessionType; 
    } 

}
