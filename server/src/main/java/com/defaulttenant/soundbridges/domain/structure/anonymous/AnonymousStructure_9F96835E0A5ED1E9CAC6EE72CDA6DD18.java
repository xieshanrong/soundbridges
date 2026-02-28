package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SecondaryNumRecordEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_9F96835E0A5ED1E9CAC6EE72CDA6DD18 {

    public SecondaryNumRecordEntity secondaryNumRecord;

    public SecondaryNumRecordEntity getSecondaryNumRecord() {
        return secondaryNumRecord;
    } 

    public void setSecondaryNumRecord(SecondaryNumRecordEntity secondaryNumRecord) {
        this.secondaryNumRecord = secondaryNumRecord; 
    } 

}
