package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class CallControlQueryReqStructure {

    @Label("用于请求重试去重，每一组绑定关系该参数具有唯一性，同一组绑定关系多次重试该参数取值相同")
    public String requestId;

    @Label("分配给合作伙伴的KEY，与鉴权参数中appId一致。")
    public String vendorKey;

    @Label("呼叫时间")
    public String callTime;

    @Label("呼叫ID")
    public String callId;

    @Label("主叫号码")
    public String callerNo;

    @Label("被叫号码")
    public String calledNo;

    @Label("是否是实体卡")
    public Boolean isPhysicalCard;

    @Label("实体卡号码")
    public String physicalCardNo;

    public String getRequestId() {
        return requestId;
    } 

    public void setRequestId(String requestId) {
        this.requestId = requestId; 
    } 

    public String getVendorKey() {
        return vendorKey;
    } 

    public void setVendorKey(String vendorKey) {
        this.vendorKey = vendorKey; 
    } 

    public String getCallTime() {
        return callTime;
    } 

    public void setCallTime(String callTime) {
        this.callTime = callTime; 
    } 

    public String getCallId() {
        return callId;
    } 

    public void setCallId(String callId) {
        this.callId = callId; 
    } 

    public String getCallerNo() {
        return callerNo;
    } 

    public void setCallerNo(String callerNo) {
        this.callerNo = callerNo; 
    } 

    public String getCalledNo() {
        return calledNo;
    } 

    public void setCalledNo(String calledNo) {
        this.calledNo = calledNo; 
    } 

    public Boolean getIsPhysicalCard() {
        return isPhysicalCard;
    } 

    public void setIsPhysicalCard(Boolean isPhysicalCard) {
        this.isPhysicalCard = isPhysicalCard; 
    } 

    public String getPhysicalCardNo() {
        return physicalCardNo;
    } 

    public void setPhysicalCardNo(String physicalCardNo) {
        this.physicalCardNo = physicalCardNo; 
    } 

}
