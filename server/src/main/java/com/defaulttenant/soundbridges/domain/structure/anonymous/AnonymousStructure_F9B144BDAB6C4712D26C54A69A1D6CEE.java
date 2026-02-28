package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.entities.MaterialRecordFrequencyEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE {

    public MaterialRecordFrequencyEntity materialRecordFrequency;

    public MaterialDetailEntity materialDetail;

    public MaterialRecordFrequencyEntity getMaterialRecordFrequency() {
        return materialRecordFrequency;
    } 

    public void setMaterialRecordFrequency(MaterialRecordFrequencyEntity materialRecordFrequency) {
        this.materialRecordFrequency = materialRecordFrequency; 
    } 

    public MaterialDetailEntity getMaterialDetail() {
        return materialDetail;
    } 

    public void setMaterialDetail(MaterialDetailEntity materialDetail) {
        this.materialDetail = materialDetail; 
    } 

}
