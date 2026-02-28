package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 

public class GetCateNumList2CustomizeControllerDto {

    public MaterTypeEnum category;

    public MaterTypeEnum getCategory() {
        return category;
    } 

    public void setCategory(MaterTypeEnum category) {
        this.category = category; 
    } 

}
