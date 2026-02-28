package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.CallRecordsEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735 {

    public CallRecordsEntity callRecords;

    public CallRecordsEntity getCallRecords() {
        return callRecords;
    } 

    public void setCallRecords(CallRecordsEntity callRecords) {
        this.callRecords = callRecords; 
    } 

}
