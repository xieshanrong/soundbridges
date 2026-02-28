package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class MsgServiceAddBlankOriginalDataStructure {

    public String authorization;

    public String serverRoot;

    public String chatbotURI;

    public MsgServiceAddBlankReqDataStructure reqData;

    public String getAuthorization() {
        return authorization;
    } 

    public void setAuthorization(String authorization) {
        this.authorization = authorization; 
    } 

    public String getServerRoot() {
        return serverRoot;
    } 

    public void setServerRoot(String serverRoot) {
        this.serverRoot = serverRoot; 
    } 

    public String getChatbotURI() {
        return chatbotURI;
    } 

    public void setChatbotURI(String chatbotURI) {
        this.chatbotURI = chatbotURI; 
    } 

    public MsgServiceAddBlankReqDataStructure getReqData() {
        return reqData;
    } 

    public void setReqData(MsgServiceAddBlankReqDataStructure reqData) {
        this.reqData = reqData; 
    } 

}
