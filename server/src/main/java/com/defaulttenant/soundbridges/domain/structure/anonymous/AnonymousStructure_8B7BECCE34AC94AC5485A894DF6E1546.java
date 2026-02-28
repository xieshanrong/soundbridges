package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.MiddleCallRecordsEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546 {

    public MiddleCallRecordsEntity middleCallRecords;

    public MiddleCallRecordsEntity getMiddleCallRecords() {
        return middleCallRecords;
    } 

    public void setMiddleCallRecords(MiddleCallRecordsEntity middleCallRecords) {
        this.middleCallRecords = middleCallRecords; 
    } 

}
