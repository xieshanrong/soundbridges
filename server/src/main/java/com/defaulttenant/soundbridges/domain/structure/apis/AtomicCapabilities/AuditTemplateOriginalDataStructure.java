package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AuditTemplateOriginalDataStructure {

    public String authorization;

    public String serverRoot;

    public String chatbotURI;

    public AuditTemplateReqDataStructure reqData;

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

    public AuditTemplateReqDataStructure getReqData() {
        return reqData;
    } 

    public void setReqData(AuditTemplateReqDataStructure reqData) {
        this.reqData = reqData; 
    } 

}
