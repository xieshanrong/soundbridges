package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.BurialPointInforEntity; 

public class AddBurialPointInformationCustomizeControllerDto {

    public BurialPointInforEntity burialPointInforParm;

    public BurialPointInforEntity getBurialPointInforParm() {
        return burialPointInforParm;
    } 

    public void setBurialPointInforParm(BurialPointInforEntity burialPointInforParm) {
        this.burialPointInforParm = burialPointInforParm; 
    } 

}
