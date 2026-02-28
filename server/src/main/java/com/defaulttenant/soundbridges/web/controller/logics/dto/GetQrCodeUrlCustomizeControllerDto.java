package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class GetQrCodeUrlCustomizeControllerDto {

    public String sessionId;

    public String uuid;

    public String queryId;

    public String getSessionId() {
        return sessionId;
    } 

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId; 
    } 

    public String getUuid() {
        return uuid;
    } 

    public void setUuid(String uuid) {
        this.uuid = uuid; 
    } 

    public String getQueryId() {
        return queryId;
    } 

    public void setQueryId(String queryId) {
        this.queryId = queryId; 
    } 

}
