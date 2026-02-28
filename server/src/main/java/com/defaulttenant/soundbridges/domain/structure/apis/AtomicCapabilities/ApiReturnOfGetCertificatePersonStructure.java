package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfGetCertificatePersonStructure {

    public String resultCode = "";

    public String desc = "";

    public String serviceTime = "";

    public CertificatePersonRspdataStructure rspdata;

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

    public CertificatePersonRspdataStructure getRspdata() {
        return rspdata;
    } 

    public void setRspdata(CertificatePersonRspdataStructure rspdata) {
        this.rspdata = rspdata; 
    } 

}
