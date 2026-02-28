package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306 {

    public CloudDiskRecordEntity cloudDiskRecord;

    public LCAPUser lCAPUser;

    public CloudDiskRecordEntity getCloudDiskRecord() {
        return cloudDiskRecord;
    } 

    public void setCloudDiskRecord(CloudDiskRecordEntity cloudDiskRecord) {
        this.cloudDiskRecord = cloudDiskRecord; 
    } 

    public LCAPUser getLCAPUser() {
        return lCAPUser;
    } 

    public void setLCAPUser(LCAPUser lCAPUser) {
        this.lCAPUser = lCAPUser; 
    } 

}
