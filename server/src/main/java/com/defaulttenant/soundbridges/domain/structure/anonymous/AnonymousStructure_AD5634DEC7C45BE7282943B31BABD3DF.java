package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.BlessingRecordsEntity; 
import com.defaulttenant.soundbridges.domain.entities.BlessingTemplateEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF {

    public BlessingRecordsEntity blessingRecords;

    public BlessingTemplateEntity blessingTemplate;

    public BlessingRecordsEntity getBlessingRecords() {
        return blessingRecords;
    } 

    public void setBlessingRecords(BlessingRecordsEntity blessingRecords) {
        this.blessingRecords = blessingRecords; 
    } 

    public BlessingTemplateEntity getBlessingTemplate() {
        return blessingTemplate;
    } 

    public void setBlessingTemplate(BlessingTemplateEntity blessingTemplate) {
        this.blessingTemplate = blessingTemplate; 
    } 

}
