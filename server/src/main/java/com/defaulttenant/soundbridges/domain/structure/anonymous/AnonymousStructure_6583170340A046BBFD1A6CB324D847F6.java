package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SysDictGroupEntity; 
import com.defaulttenant.soundbridges.domain.entities.SysDictItemEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_6583170340A046BBFD1A6CB324D847F6 {

    public SysDictGroupEntity sysDictGroup;

    public SysDictItemEntity sysDictItem;

    public SysDictGroupEntity getSysDictGroup() {
        return sysDictGroup;
    } 

    public void setSysDictGroup(SysDictGroupEntity sysDictGroup) {
        this.sysDictGroup = sysDictGroup; 
    } 

    public SysDictItemEntity getSysDictItem() {
        return sysDictItem;
    } 

    public void setSysDictItem(SysDictItemEntity sysDictItem) {
        this.sysDictItem = sysDictItem; 
    } 

}
