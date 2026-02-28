package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.ActivityResourceAllocationEntity; 

public class ActivityResourceAllocationCreateNewCustomizeControllerDto {

    public ActivityResourceAllocationEntity activityResourceAllocation;

    public ActivityResourceAllocationEntity getActivityResourceAllocation() {
        return activityResourceAllocation;
    } 

    public void setActivityResourceAllocation(ActivityResourceAllocationEntity activityResourceAllocation) {
        this.activityResourceAllocation = activityResourceAllocation; 
    } 

}
