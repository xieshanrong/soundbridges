package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonProperty; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfNewCallsubscriptionStructure {

    public String resultCode = "";

    public String desc = "";

    public SubscriptionRspDataStructure rspData;

    public String serviceTime = "";

    @JsonProperty("rspdata")
    public SubscriptionRspDataStructure rspdata2;

    public String getResultCode() {
        return resultCode;
    } 

    public void setResultCode(String resultCode) {
        this.resultCode = resultCode; 
    } 

    public String getDesc() {
        return desc;
    } 

    public void setDesc(String desc) {
        this.desc = desc; 
    } 

    public SubscriptionRspDataStructure getRspData() {
        return rspData;
    } 

    public void setRspData(SubscriptionRspDataStructure rspData) {
        this.rspData = rspData; 
    } 

    public String getServiceTime() {
        return serviceTime;
    } 

    public void setServiceTime(String serviceTime) {
        this.serviceTime = serviceTime; 
    } 

    public SubscriptionRspDataStructure getRspdata2() {
        return rspdata2;
    } 

    public void setRspdata2(SubscriptionRspDataStructure rspdata2) {
        this.rspdata2 = rspdata2; 
    } 

}
