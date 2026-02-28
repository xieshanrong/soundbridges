package com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ContractRootHeadStructure {

    public String apiId;

    public String channelCode;

    public String transactionId;

    public String reqTime;

    public String sign;

    public String version;

    public String getApiId() {
        return apiId;
    } 

    public void setApiId(String apiId) {
        this.apiId = apiId; 
    } 

    public String getChannelCode() {
        return channelCode;
    } 

    public void setChannelCode(String channelCode) {
        this.channelCode = channelCode; 
    } 

    public String getTransactionId() {
        return transactionId;
    } 

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId; 
    } 

    public String getReqTime() {
        return reqTime;
    } 

    public void setReqTime(String reqTime) {
        this.reqTime = reqTime; 
    } 

    public String getSign() {
        return sign;
    } 

    public void setSign(String sign) {
        this.sign = sign; 
    } 

    public String getVersion() {
        return version;
    } 

    public void setVersion(String version) {
        this.version = version; 
    } 

}
