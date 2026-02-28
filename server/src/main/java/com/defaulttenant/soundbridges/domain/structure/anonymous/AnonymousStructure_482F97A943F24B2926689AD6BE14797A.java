package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SysDictItemEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_482F97A943F24B2926689AD6BE14797A {

    public SysDictItemEntity sysDictItem;

    public SysDictItemEntity getSysDictItem() {
        return sysDictItem;
    } 

    public void setSysDictItem(SysDictItemEntity sysDictItem) {
        this.sysDictItem = sysDictItem; 
    } 

}
