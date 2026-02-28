package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.LCAPLogicMeta; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45 {

    public LCAPLogicMeta lCAPLogicMeta;

    public LCAPLogicMeta getLCAPLogicMeta() {
        return lCAPLogicMeta;
    } 

    public void setLCAPLogicMeta(LCAPLogicMeta lCAPLogicMeta) {
        this.lCAPLogicMeta = lCAPLogicMeta; 
    } 

}
