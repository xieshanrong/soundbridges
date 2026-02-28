package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.PhraseTypeEnum; 

public class GetphraseListByType2CustomizeControllerDto {

    public PhraseTypeEnum type;

    public PhraseTypeEnum getType() {
        return type;
    } 

    public void setType(PhraseTypeEnum type) {
        this.type = type; 
    } 

}
