package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.domain.entities.NewCallIdentifierEntity; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_58DA9706F91775903B6422D7209DA239 {

    public NewCallIdentifierEntity newCallIdentifier;

    public NewCallIdentifierEntity getNewCallIdentifier() {
        return newCallIdentifier;
    } 

    public void setNewCallIdentifier(NewCallIdentifierEntity newCallIdentifier) {
        this.newCallIdentifier = newCallIdentifier; 
    } 

}
