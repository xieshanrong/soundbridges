package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SmsSendRecordEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6 {

    public SmsSendRecordEntity smsSendRecord;

    public SmsSendRecordEntity getSmsSendRecord() {
        return smsSendRecord;
    } 

    public void setSmsSendRecord(SmsSendRecordEntity smsSendRecord) {
        this.smsSendRecord = smsSendRecord; 
    } 

}
