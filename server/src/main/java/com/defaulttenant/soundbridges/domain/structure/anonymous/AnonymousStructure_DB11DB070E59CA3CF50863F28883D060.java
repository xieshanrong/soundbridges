package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.ActivityStatisticsEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_DB11DB070E59CA3CF50863F28883D060 {

    public ActivityStatisticsEntity activityStatistics;

    public ActivityStatisticsEntity getActivityStatistics() {
        return activityStatistics;
    } 

    public void setActivityStatistics(ActivityStatisticsEntity activityStatistics) {
        this.activityStatistics = activityStatistics; 
    } 

}
