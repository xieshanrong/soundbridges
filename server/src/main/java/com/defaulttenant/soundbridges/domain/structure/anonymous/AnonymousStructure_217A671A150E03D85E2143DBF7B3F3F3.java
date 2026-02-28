package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.ActivityResourceAllocationEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3 {

    public ActivityResourceAllocationEntity activityResourceAllocation;

    public ActivityResourceAllocationEntity getActivityResourceAllocation() {
        return activityResourceAllocation;
    } 

    public void setActivityResourceAllocation(ActivityResourceAllocationEntity activityResourceAllocation) {
        this.activityResourceAllocation = activityResourceAllocation; 
    } 

}
