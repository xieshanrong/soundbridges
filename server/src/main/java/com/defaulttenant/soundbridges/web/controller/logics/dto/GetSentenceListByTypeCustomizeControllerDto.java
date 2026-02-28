package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.SentenceTypeEnum; 

public class GetSentenceListByTypeCustomizeControllerDto {

    public SentenceTypeEnum type;

    public SentenceTypeEnum getType() {
        return type;
    } 

    public void setType(SentenceTypeEnum type) {
        this.type = type; 
    } 

}
