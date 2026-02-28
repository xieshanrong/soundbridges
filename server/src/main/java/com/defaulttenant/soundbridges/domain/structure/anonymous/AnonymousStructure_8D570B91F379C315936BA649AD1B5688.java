package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_8D570B91F379C315936BA649AD1B5688 {

    public AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185 cloudDiskRecord;

    public AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185 getCloudDiskRecord() {
        return cloudDiskRecord;
    } 

    public void setCloudDiskRecord(AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185 cloudDiskRecord) {
        this.cloudDiskRecord = cloudDiskRecord; 
    } 

}
