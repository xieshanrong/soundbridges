package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_8354C550D133094CD0DB290C29839B09 {

    public AnonymousStructure_09836C5E2DEFA33EBE131C8DCF06132E activityResourceAllocation;

    public AnonymousStructure_09836C5E2DEFA33EBE131C8DCF06132E getActivityResourceAllocation() {
        return activityResourceAllocation;
    } 

    public void setActivityResourceAllocation(AnonymousStructure_09836C5E2DEFA33EBE131C8DCF06132E activityResourceAllocation) {
        this.activityResourceAllocation = activityResourceAllocation; 
    } 

}
