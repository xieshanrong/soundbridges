package com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class QueryUserModelsRspStructure {

    public String id;

    public String name;

    public String trainFinishTime;

    public Long modelType;

    public String getId() {
        return id;
    } 

    public void setId(String id) {
        this.id = id; 
    } 

    public String getName() {
        return name;
    } 

    public void setName(String name) {
        this.name = name; 
    } 

    public String getTrainFinishTime() {
        return trainFinishTime;
    } 

    public void setTrainFinishTime(String trainFinishTime) {
        this.trainFinishTime = trainFinishTime; 
    } 

    public Long getModelType() {
        return modelType;
    } 

    public void setModelType(Long modelType) {
        this.modelType = modelType; 
    } 

}
