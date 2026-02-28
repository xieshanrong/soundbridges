package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 

public class GetMaterialCategoryCustomizeControllerDto {

    public MaterTypeEnum type;

    public MaterTypeEnum getType() {
        return type;
    } 

    public void setType(MaterTypeEnum type) {
        this.type = type; 
    } 

}
