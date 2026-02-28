package com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfPcUploadFileRequestStructure {

    public String resultCode = "";

    public String desc = "";

    public String serviceTime = "";

    public UploadFileRequestRspDataStructure rspdata;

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

    public UploadFileRequestRspDataStructure getRspdata() {
        return rspdata;
    } 

    public void setRspdata(UploadFileRequestRspDataStructure rspdata) {
        this.rspdata = rspdata; 
    } 

}
