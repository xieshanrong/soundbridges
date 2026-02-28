package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.IsUseEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.LocalDate; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_EE09012969D09ED34CED05CBAC2322A3 {

    public String modelId;

    public IsUseEnumEnum isUse;

    public Boolean viewed;

    public String accuracyRate;

    public LocalDate startTime;

    public String taskId;

    public Long trainingDataVolume;

    public String trainingModel;

    public Long id;

    public String getModelId() {
        return modelId;
    } 

    public void setModelId(String modelId) {
        this.modelId = modelId; 
    } 

    public IsUseEnumEnum getIsUse() {
        return isUse;
    } 

    public void setIsUse(IsUseEnumEnum isUse) {
        this.isUse = isUse; 
    } 

    public Boolean getViewed() {
        return viewed;
    } 

    public void setViewed(Boolean viewed) {
        this.viewed = viewed; 
    } 

    public String getAccuracyRate() {
        return accuracyRate;
    } 

    public void setAccuracyRate(String accuracyRate) {
        this.accuracyRate = accuracyRate; 
    } 

    public LocalDate getStartTime() {
        return startTime;
    } 

    public void setStartTime(LocalDate startTime) {
        this.startTime = startTime; 
    } 

    public String getTaskId() {
        return taskId;
    } 

    public void setTaskId(String taskId) {
        this.taskId = taskId; 
    } 

    public Long getTrainingDataVolume() {
        return trainingDataVolume;
    } 

    public void setTrainingDataVolume(Long trainingDataVolume) {
        this.trainingDataVolume = trainingDataVolume; 
    } 

    public String getTrainingModel() {
        return trainingModel;
    } 

    public void setTrainingModel(String trainingModel) {
        this.trainingModel = trainingModel; 
    } 

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

}
