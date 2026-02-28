package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class MiddleNumRecordVoStructure {

    @Label("呼叫id")
    public String callId;

    @Label("主叫号码")
    public String callerNo;

    @Label("被叫号码")
    public String calledNo;

    @Label("中间号")
    public String middleNum;

    @Label("事件")
    public String event;

    @Label("事件时间")
    public String callTime;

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

    public String getMiddleNum() {
        return middleNum;
    } 

    public void setMiddleNum(String middleNum) {
        this.middleNum = middleNum; 
    } 

    public String getEvent() {
        return event;
    } 

    public void setEvent(String event) {
        this.event = event; 
    } 

    public String getCallTime() {
        return callTime;
    } 

    public void setCallTime(String callTime) {
        this.callTime = callTime; 
    } 

}
