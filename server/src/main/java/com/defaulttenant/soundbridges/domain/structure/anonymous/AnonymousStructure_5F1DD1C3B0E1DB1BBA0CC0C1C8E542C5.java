package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.LCAPRowRuleItem; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_5F1DD1C3B0E1DB1BBA0CC0C1C8E542C5 {

    public LCAPRowRuleItem lCAPRowRuleItem;

    public LCAPRowRuleItem getLCAPRowRuleItem() {
        return lCAPRowRuleItem;
    } 

    public void setLCAPRowRuleItem(LCAPRowRuleItem lCAPRowRuleItem) {
        this.lCAPRowRuleItem = lCAPRowRuleItem; 
    } 

}
