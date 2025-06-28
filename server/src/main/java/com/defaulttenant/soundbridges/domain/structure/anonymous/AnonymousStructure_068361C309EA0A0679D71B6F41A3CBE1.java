package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_068361C309EA0A0679D71B6F41A3CBE1 {

    public MaterialDetailEntity materialDetail;

    public MaterialDetailEntity getMaterialDetail() {
        return materialDetail;
    } 

    public void setMaterialDetail(MaterialDetailEntity materialDetail) {
        this.materialDetail = materialDetail; 
    } 

}
