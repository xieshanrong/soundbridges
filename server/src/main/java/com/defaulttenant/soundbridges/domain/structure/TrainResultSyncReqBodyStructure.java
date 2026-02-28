package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class TrainResultSyncReqBodyStructure {

    @Label("手机号（AES加密）")
    public String msisdn;

    @Label("模型ID")
    public String modelId;

    @Label("模型名称")
    public String name;

    @Label("训练完成时间")
    public String trainFinishTime;

    @Label("训练结果")
    public String trainResult;

    @Label("模型准确率")
    public String wer;

    @Label("任务id")
    public String taskId;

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

    public String getTrainResult() {
        return trainResult;
    } 

    public void setTrainResult(String trainResult) {
        this.trainResult = trainResult; 
    } 

    public String getWer() {
        return wer;
    } 

    public void setWer(String wer) {
        this.wer = wer; 
    } 

    public String getTaskId() {
        return taskId;
    } 

    public void setTaskId(String taskId) {
        this.taskId = taskId; 
    } 

}
