package com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class TrainingModelsRequestStructure {

    public String msisdn;

    public String modelId;

    public String trainModelName;

    public String getMsisdn() {
        return msisdn;
    } 

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn; 
    } 

    public String getModelId() {
        return modelId;
    } 

    public void setModelId(String modelId) {
        this.modelId = modelId; 
    } 

    public String getTrainModelName() {
        return trainModelName;
    } 

    public void setTrainModelName(String trainModelName) {
        this.trainModelName = trainModelName; 
    } 

}
