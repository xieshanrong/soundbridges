package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class IsTwoNumberRspDataStructure {

    public String responseSEQ;

    public String responseTime;

    public String responseCode;

    public String requestSEQ;

    public String apId;

    public String appId;

    public String servCode;

    public IsTwoNumberServResultStructure servResult;

    public String getResponseSEQ() {
        return responseSEQ;
    } 

    public void setResponseSEQ(String responseSEQ) {
        this.responseSEQ = responseSEQ; 
    } 

    public String getResponseTime() {
        return responseTime;
    } 

    public void setResponseTime(String responseTime) {
        this.responseTime = responseTime; 
    } 

    public String getResponseCode() {
        return responseCode;
    } 

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode; 
    } 

    public String getRequestSEQ() {
        return requestSEQ;
    } 

    public void setRequestSEQ(String requestSEQ) {
        this.requestSEQ = requestSEQ; 
    } 

    public String getApId() {
        return apId;
    } 

    public void setApId(String apId) {
        this.apId = apId; 
    } 

    public String getAppId() {
        return appId;
    } 

    public void setAppId(String appId) {
        this.appId = appId; 
    } 

    public String getServCode() {
        return servCode;
    } 

    public void setServCode(String servCode) {
        this.servCode = servCode; 
    } 

    public IsTwoNumberServResultStructure getServResult() {
        return servResult;
    } 

    public void setServResult(IsTwoNumberServResultStructure servResult) {
        this.servResult = servResult; 
    } 

}
