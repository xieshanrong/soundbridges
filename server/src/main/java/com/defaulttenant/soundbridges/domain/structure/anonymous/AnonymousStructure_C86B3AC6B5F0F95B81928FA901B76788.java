package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.UserCancelRecordEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788 {

    public UserCancelRecordEntity userCancelRecord;

    public UserCancelRecordEntity getUserCancelRecord() {
        return userCancelRecord;
    } 

    public void setUserCancelRecord(UserCancelRecordEntity userCancelRecord) {
        this.userCancelRecord = userCancelRecord; 
    } 

}
