package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_69EA1A0749CD196AC051D32A92B0D516 {

    public String materialName;

    public String getMaterialName() {
        return materialName;
    } 

    public void setMaterialName(String materialName) {
        this.materialName = materialName; 
    } 

}
