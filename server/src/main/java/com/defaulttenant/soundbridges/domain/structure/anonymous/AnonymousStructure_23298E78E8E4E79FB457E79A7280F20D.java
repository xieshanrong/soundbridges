package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.ActivityResourceCollectionRecordEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D {

    public ActivityResourceCollectionRecordEntity activityResourceCollectionRecord;

    public ActivityResourceCollectionRecordEntity getActivityResourceCollectionRecord() {
        return activityResourceCollectionRecord;
    } 

    public void setActivityResourceCollectionRecord(ActivityResourceCollectionRecordEntity activityResourceCollectionRecord) {
        this.activityResourceCollectionRecord = activityResourceCollectionRecord; 
    } 

}
