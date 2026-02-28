package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A {

    public CloudDiskRecordEntity cloudDiskRecord;

    public CloudDiskRecordEntity getCloudDiskRecord() {
        return cloudDiskRecord;
    } 

    public void setCloudDiskRecord(CloudDiskRecordEntity cloudDiskRecord) {
        this.cloudDiskRecord = cloudDiskRecord; 
    } 

}
