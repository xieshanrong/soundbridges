package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.structure.SecondStageUploadVoStructure; 

public class CloudUploadSecondStageCustomizeControllerDto {

    public SecondStageUploadVoStructure vo;

    public SecondStageUploadVoStructure getVo() {
        return vo;
    } 

    public void setVo(SecondStageUploadVoStructure vo) {
        this.vo = vo; 
    } 

}
