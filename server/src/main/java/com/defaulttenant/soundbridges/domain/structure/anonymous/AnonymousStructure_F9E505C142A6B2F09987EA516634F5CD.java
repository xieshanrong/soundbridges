package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.LCAPDepartment; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD {

    public LCAPDepartment lCAPDepartment;

    public LCAPDepartment getLCAPDepartment() {
        return lCAPDepartment;
    } 

    public void setLCAPDepartment(LCAPDepartment lCAPDepartment) {
        this.lCAPDepartment = lCAPDepartment; 
    } 

}
