package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 

public class GetMaterialExportCustomizeControllerDto {

    public MaterTypeEnum categoty;

    public MaterTypeEnum getCategoty() {
        return categoty;
    } 

    public void setCategoty(MaterTypeEnum categoty) {
        this.categoty = categoty; 
    } 

}
