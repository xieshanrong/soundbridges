package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.LCAPDataPermission; 

public class LCAPCreateDataPermissionCustomizeControllerDto {

    public LCAPDataPermission dataPermission;

    public LCAPDataPermission getDataPermission() {
        return dataPermission;
    } 

    public void setDataPermission(LCAPDataPermission dataPermission) {
        this.dataPermission = dataPermission; 
    } 

}
