package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SysDictGroupEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_581F4B07E48163B810A540AA11794EA5 {

    public SysDictGroupEntity sysDictGroup;

    public SysDictGroupEntity getSysDictGroup() {
        return sysDictGroup;
    } 

    public void setSysDictGroup(SysDictGroupEntity sysDictGroup) {
        this.sysDictGroup = sysDictGroup; 
    } 

}
