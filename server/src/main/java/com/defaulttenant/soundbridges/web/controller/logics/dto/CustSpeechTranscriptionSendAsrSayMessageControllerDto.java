package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.cola.custSpeechTranscription.cust.CustMessageRequest; 

public class CustSpeechTranscriptionSendAsrSayMessageControllerDto {

    public CustMessageRequest request;

    public CustMessageRequest getRequest() {
        return request;
    } 

    public void setRequest(CustMessageRequest request) {
        this.request = request; 
    } 

}
