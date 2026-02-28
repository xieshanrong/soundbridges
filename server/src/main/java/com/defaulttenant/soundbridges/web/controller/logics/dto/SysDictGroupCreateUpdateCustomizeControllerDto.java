package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.SysDictGroupEntity; 

public class SysDictGroupCreateUpdateCustomizeControllerDto {

    public SysDictGroupEntity sysDictGroup;

    public SysDictGroupEntity getSysDictGroup() {
        return sysDictGroup;
    } 

    public void setSysDictGroup(SysDictGroupEntity sysDictGroup) {
        this.sysDictGroup = sysDictGroup; 
    } 

}
