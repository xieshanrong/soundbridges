package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.MaterialRecordFrequencyEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_0481B806CBDD1EED1F21958553624279 {

    public MaterialRecordFrequencyEntity materialRecordFrequency;

    public MaterialRecordFrequencyEntity getMaterialRecordFrequency() {
        return materialRecordFrequency;
    } 

    public void setMaterialRecordFrequency(MaterialRecordFrequencyEntity materialRecordFrequency) {
        this.materialRecordFrequency = materialRecordFrequency; 
    } 

}
