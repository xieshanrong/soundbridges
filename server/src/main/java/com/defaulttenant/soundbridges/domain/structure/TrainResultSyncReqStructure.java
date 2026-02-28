package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class TrainResultSyncReqStructure {

    @Label("渠道编码，由能力平台分配")
    public String appId;

    @Label("交易唯一编码")
    public String seq;

    @Label("操作时间")
    public String timeStamp;

    public String cmdType;

    public String sign;

    public TrainResultSyncReqBodyStructure body;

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

    public TrainResultSyncReqBodyStructure getBody() {
        return body;
    } 

    public void setBody(TrainResultSyncReqBodyStructure body) {
        this.body = body; 
    } 

}
