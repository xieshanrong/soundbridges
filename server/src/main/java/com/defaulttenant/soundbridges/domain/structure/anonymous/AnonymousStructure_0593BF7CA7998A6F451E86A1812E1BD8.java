package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.LCAPColumnRule; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_0593BF7CA7998A6F451E86A1812E1BD8 {

    public LCAPColumnRule lCAPColumnRule;

    public LCAPColumnRule getLCAPColumnRule() {
        return lCAPColumnRule;
    } 

    public void setLCAPColumnRule(LCAPColumnRule lCAPColumnRule) {
        this.lCAPColumnRule = lCAPColumnRule; 
    } 

}
