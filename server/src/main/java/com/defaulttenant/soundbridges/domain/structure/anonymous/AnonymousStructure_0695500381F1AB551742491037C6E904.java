package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.LCAPEntityMeta; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_0695500381F1AB551742491037C6E904 {

    public LCAPEntityMeta lCAPEntityMeta;

    public LCAPEntityMeta getLCAPEntityMeta() {
        return lCAPEntityMeta;
    } 

    public void setLCAPEntityMeta(LCAPEntityMeta lCAPEntityMeta) {
        this.lCAPEntityMeta = lCAPEntityMeta; 
    } 

}
