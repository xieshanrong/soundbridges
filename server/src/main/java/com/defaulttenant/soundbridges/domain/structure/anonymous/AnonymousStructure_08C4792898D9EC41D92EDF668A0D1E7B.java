package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B {

    public AnonymousStructure_FC5A671F3E25D2262907D64A4E790C2D lCAPUser;

    public AnonymousStructure_FC5A671F3E25D2262907D64A4E790C2D getLCAPUser() {
        return lCAPUser;
    } 

    public void setLCAPUser(AnonymousStructure_FC5A671F3E25D2262907D64A4E790C2D lCAPUser) {
        this.lCAPUser = lCAPUser; 
    } 

}
