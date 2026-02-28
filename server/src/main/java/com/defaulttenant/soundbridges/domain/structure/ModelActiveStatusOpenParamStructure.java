package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ModelActiveStatusOpenParamStructure {

    @Label("appId")
    public String appId;

    @Label("序列号")
    public String seq;

    @Label("时间戳")
    public String timeStamp;

    @Label("接口类型")
    public String cmdType;

    @Label("签名")
    public String sign;

    @Label("业务入参")
    public ModelActiveStatusParamStructure body;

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

    public ModelActiveStatusParamStructure getBody() {
        return body;
    } 

    public void setBody(ModelActiveStatusParamStructure body) {
        this.body = body; 
    } 

}
