package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUserDeptMapping; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_E5994FA37CC5E886496A953F474F4C81 {

    public LCAPUserDeptMapping lCAPUserDeptMapping;

    public LCAPUserDeptMapping getLCAPUserDeptMapping() {
        return lCAPUserDeptMapping;
    } 

    public void setLCAPUserDeptMapping(LCAPUserDeptMapping lCAPUserDeptMapping) {
        this.lCAPUserDeptMapping = lCAPUserDeptMapping; 
    } 

}
