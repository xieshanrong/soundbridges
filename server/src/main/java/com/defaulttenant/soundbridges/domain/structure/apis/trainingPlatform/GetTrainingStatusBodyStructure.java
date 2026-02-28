package com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class GetTrainingStatusBodyStructure {

    public String appId;

    public String seq;

    public String timeStamp;

    public String cmdType = "getTrainingStatus";

    public String sign;

    public TrainingStatusRequestStructure body;

    public String getAppId() {
        return appId;
    } 

    public void setAppId(String appId) {
        this.appId = appId; 
    } 

    public String getSeq() {
        return seq;
    } 

    public void setSeq(String seq) {
        this.seq = seq; 
    } 

    public String getTimeStamp() {
        return timeStamp;
    } 

    public void setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp; 
    } 

    public String getCmdType() {
        return cmdType;
    } 

    public void setCmdType(String cmdType) {
        this.cmdType = cmdType; 
    } 

    public String getSign() {
        return sign;
    } 

    public void setSign(String sign) {
        this.sign = sign; 
    } 

    public TrainingStatusRequestStructure getBody() {
        return body;
    } 

    public void setBody(TrainingStatusRequestStructure body) {
        this.body = body; 
    } 

}
