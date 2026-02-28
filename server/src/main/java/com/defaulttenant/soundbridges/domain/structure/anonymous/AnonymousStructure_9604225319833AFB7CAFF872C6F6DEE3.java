package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.InviterRecordEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3 {

    public InviterRecordEntity inviterRecord;

    public InviterRecordEntity getInviterRecord() {
        return inviterRecord;
    } 

    public void setInviterRecord(InviterRecordEntity inviterRecord) {
        this.inviterRecord = inviterRecord; 
    } 

}
