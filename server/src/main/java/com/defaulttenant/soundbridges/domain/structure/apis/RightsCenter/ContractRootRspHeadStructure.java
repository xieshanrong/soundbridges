package com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ContractRootRspHeadStructure {

    public String reqTime;

    public String sign;

    public String transactionId;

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

    public String getTransactionId() {
        return transactionId;
    } 

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId; 
    } 

}
