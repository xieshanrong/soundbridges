package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.NewCallIdentifierEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5 {

    public NewCallIdentifierEntity newCallIdentifier;

    public NewCallIdentifierEntity getNewCallIdentifier() {
        return newCallIdentifier;
    } 

    public void setNewCallIdentifier(NewCallIdentifierEntity newCallIdentifier) {
        this.newCallIdentifier = newCallIdentifier; 
    } 

}
