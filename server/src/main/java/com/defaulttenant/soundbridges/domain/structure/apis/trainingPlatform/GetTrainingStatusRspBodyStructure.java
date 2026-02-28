package com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class GetTrainingStatusRspBodyStructure {

    public String status;

    public String progress;

    public String epochRemainingTime;

    public String totalRemainingTime;

    public String getStatus() {
        return status;
    } 

    public void setStatus(String status) {
        this.status = status; 
    } 

    public String getProgress() {
        return progress;
    } 

    public void setProgress(String progress) {
        this.progress = progress; 
    } 

    public String getEpochRemainingTime() {
        return epochRemainingTime;
    } 

    public void setEpochRemainingTime(String epochRemainingTime) {
        this.epochRemainingTime = epochRemainingTime; 
    } 

    public String getTotalRemainingTime() {
        return totalRemainingTime;
    } 

    public void setTotalRemainingTime(String totalRemainingTime) {
        this.totalRemainingTime = totalRemainingTime; 
    } 

}
