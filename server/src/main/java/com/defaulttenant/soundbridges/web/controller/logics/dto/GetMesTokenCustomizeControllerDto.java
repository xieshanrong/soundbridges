package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.structure.MesTokenVoStructure; 

public class GetMesTokenCustomizeControllerDto {

    public MesTokenVoStructure vo;

    public MesTokenVoStructure getVo() {
        return vo;
    } 

    public void setVo(MesTokenVoStructure vo) {
        this.vo = vo; 
    } 

}
