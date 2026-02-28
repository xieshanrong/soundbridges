package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.BlessingTemplateEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_310432043DFE8BC77AECF00797773AB6 {

    public BlessingTemplateEntity blessingTemplate;

    public BlessingTemplateEntity getBlessingTemplate() {
        return blessingTemplate;
    } 

    public void setBlessingTemplate(BlessingTemplateEntity blessingTemplate) {
        this.blessingTemplate = blessingTemplate; 
    } 

}
