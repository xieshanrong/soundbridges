package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.BlessingRecordsEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8 {

    public BlessingRecordsEntity blessingRecords;

    public BlessingRecordsEntity getBlessingRecords() {
        return blessingRecords;
    } 

    public void setBlessingRecords(BlessingRecordsEntity blessingRecords) {
        this.blessingRecords = blessingRecords; 
    } 

}
