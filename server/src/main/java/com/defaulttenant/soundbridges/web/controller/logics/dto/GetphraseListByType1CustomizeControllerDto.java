package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.SelfDirectedPracticeTypeEnum; 

public class GetphraseListByType1CustomizeControllerDto {

    public SelfDirectedPracticeTypeEnum type;

    public SelfDirectedPracticeTypeEnum getType() {
        return type;
    } 

    public void setType(SelfDirectedPracticeTypeEnum type) {
        this.type = type; 
    } 

}
