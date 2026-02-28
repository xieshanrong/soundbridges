package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class GetUpdateQrCodeShareCustomizeControllerDto {

    public String sessionId;

    public String uuid;

    public String updateType;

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

    public String getUpdateType() {
        return updateType;
    } 

    public void setUpdateType(String updateType) {
        this.updateType = updateType; 
    } 

}
