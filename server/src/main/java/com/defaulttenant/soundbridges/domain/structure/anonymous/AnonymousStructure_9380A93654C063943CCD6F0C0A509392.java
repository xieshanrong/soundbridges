package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_9380A93654C063943CCD6F0C0A509392 {

    public AnonymousStructure_68DB3BC8E9A00D48246EFF1E040EBF7D lCAPUser;

    public AnonymousStructure_68DB3BC8E9A00D48246EFF1E040EBF7D getLCAPUser() {
        return lCAPUser;
    } 

    public void setLCAPUser(AnonymousStructure_68DB3BC8E9A00D48246EFF1E040EBF7D lCAPUser) {
        this.lCAPUser = lCAPUser; 
    } 

}
