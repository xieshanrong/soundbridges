package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.BurialPointInforEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_671418A7006112B0C46D670B76F7DF4B {

    public BurialPointInforEntity burialPointInfor;

    public BurialPointInforEntity getBurialPointInfor() {
        return burialPointInfor;
    } 

    public void setBurialPointInfor(BurialPointInforEntity burialPointInfor) {
        this.burialPointInfor = burialPointInfor; 
    } 

}
