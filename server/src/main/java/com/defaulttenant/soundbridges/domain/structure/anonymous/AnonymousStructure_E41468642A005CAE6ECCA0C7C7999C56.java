package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_E41468642A005CAE6ECCA0C7C7999C56 {

    public AnonymousStructure_E1EE631B2D386EAB7E9D8FBA02904D64 cloudDiskRecord;

    public AnonymousStructure_E1EE631B2D386EAB7E9D8FBA02904D64 getCloudDiskRecord() {
        return cloudDiskRecord;
    } 

    public void setCloudDiskRecord(AnonymousStructure_E1EE631B2D386EAB7E9D8FBA02904D64 cloudDiskRecord) {
        this.cloudDiskRecord = cloudDiskRecord; 
    } 

}
