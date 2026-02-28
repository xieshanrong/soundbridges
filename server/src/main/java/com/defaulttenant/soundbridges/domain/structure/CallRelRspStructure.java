package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class CallRelRspStructure {

    @Label("号码A")
    public String numA;

    @Label("号码B")
    public String numB;

    @Label("听障号码")
    public String listeningPh;

    @Label("呼叫ID，呼叫唯一标识")
    public String callId;

    public String getNumA() {
        return numA;
    } 

    public void setNumA(String numA) {
        this.numA = numA; 
    } 

    public String getNumB() {
        return numB;
    } 

    public void setNumB(String numB) {
        this.numB = numB; 
    } 

    public String getListeningPh() {
        return listeningPh;
    } 

    public void setListeningPh(String listeningPh) {
        this.listeningPh = listeningPh; 
    } 

    public String getCallId() {
        return callId;
    } 

    public void setCallId(String callId) {
        this.callId = callId; 
    } 

}
