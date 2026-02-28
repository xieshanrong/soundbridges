package com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ContractRootRspBodyStructure {

    public String resultCode;

    public String resultMsg;

    public String orderNo;

    public String requestId;

    public String webURL;

    public String getResultCode() {
        return resultCode;
    } 

    public void setResultCode(String resultCode) {
        this.resultCode = resultCode; 
    } 

    public String getResultMsg() {
        return resultMsg;
    } 

    public void setResultMsg(String resultMsg) {
        this.resultMsg = resultMsg; 
    } 

    public String getOrderNo() {
        return orderNo;
    } 

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo; 
    } 

    public String getRequestId() {
        return requestId;
    } 

    public void setRequestId(String requestId) {
        this.requestId = requestId; 
    } 

    public String getWebURL() {
        return webURL;
    } 

    public void setWebURL(String webURL) {
        this.webURL = webURL; 
    } 

}
