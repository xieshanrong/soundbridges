package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_52ED689006BABB90A88084FDF1C0E70E {

    public AnonymousStructure_A105FCC1BE9EC4A6126A88AEBCFDFDC7 newCallIdentifier;

    public AnonymousStructure_A105FCC1BE9EC4A6126A88AEBCFDFDC7 getNewCallIdentifier() {
        return newCallIdentifier;
    } 

    public void setNewCallIdentifier(AnonymousStructure_A105FCC1BE9EC4A6126A88AEBCFDFDC7 newCallIdentifier) {
        this.newCallIdentifier = newCallIdentifier; 
    } 

}
