package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_A93B1AE06DE176675E861B65F79B9E00 {

    public AnonymousStructure_A4C474E2E38AB78FD105F6A3C1EFA1EB materialDetail;

    public AnonymousStructure_A4C474E2E38AB78FD105F6A3C1EFA1EB getMaterialDetail() {
        return materialDetail;
    } 

    public void setMaterialDetail(AnonymousStructure_A4C474E2E38AB78FD105F6A3C1EFA1EB materialDetail) {
        this.materialDetail = materialDetail; 
    } 

}
