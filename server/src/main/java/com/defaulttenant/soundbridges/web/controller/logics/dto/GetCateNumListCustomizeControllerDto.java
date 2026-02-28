package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 

public class GetCateNumListCustomizeControllerDto {

    public MaterTypeEnum category;

    public MaterTypeEnum getCategory() {
        return category;
    } 

    public void setCategory(MaterTypeEnum category) {
        this.category = category; 
    } 

}
