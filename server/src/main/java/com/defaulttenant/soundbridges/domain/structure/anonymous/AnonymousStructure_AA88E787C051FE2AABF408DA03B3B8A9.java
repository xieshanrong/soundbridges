package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_AA88E787C051FE2AABF408DA03B3B8A9 {

    public AnonymousStructure_14964E55728C37A2377DB8F64DE9D9D4 lCAPUser;

    public AnonymousStructure_14964E55728C37A2377DB8F64DE9D9D4 getLCAPUser() {
        return lCAPUser;
    } 

    public void setLCAPUser(AnonymousStructure_14964E55728C37A2377DB8F64DE9D9D4 lCAPUser) {
        this.lCAPUser = lCAPUser; 
    } 

}
