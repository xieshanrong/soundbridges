package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfMsgServiceAddBlankStructure {

    public String resultCode = "";

    public String desc = "";

    public String serviceTime = "";

    public MsgServiceAddBlankRspDataStructure rspData;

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

    public String getServiceTime() {
        return serviceTime;
    } 

    public void setServiceTime(String serviceTime) {
        this.serviceTime = serviceTime; 
    } 

    public MsgServiceAddBlankRspDataStructure getRspData() {
        return rspData;
    } 

    public void setRspData(MsgServiceAddBlankRspDataStructure rspData) {
        this.rspData = rspData; 
    } 

}
