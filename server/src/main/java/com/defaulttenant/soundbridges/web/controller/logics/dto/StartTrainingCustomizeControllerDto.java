package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class StartTrainingCustomizeControllerDto {

    public String trainModelName;

    public String ph;

    public Long modelSetId;

    public String getTrainModelName() {
        return trainModelName;
    } 

    public void setTrainModelName(String trainModelName) {
        this.trainModelName = trainModelName; 
    } 

    public String getPh() {
        return ph;
    } 

    public void setPh(String ph) {
        this.ph = ph; 
    } 

    public Long getModelSetId() {
        return modelSetId;
    } 

    public void setModelSetId(Long modelSetId) {
        this.modelSetId = modelSetId; 
    } 

}
