package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.SysDictItemEntity; 

public class SysDictItemCreateUpdateCustomizeControllerDto {

    public SysDictItemEntity sysDictItem;

    public SysDictItemEntity getSysDictItem() {
        return sysDictItem;
    } 

    public void setSysDictItem(SysDictItemEntity sysDictItem) {
        this.sysDictItem = sysDictItem; 
    } 

}
