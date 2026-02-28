package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.SessionTypeEnumEnum; 
import java.time.ZonedDateTime; 

public class FetchCurUserSessionContentPageCustomizeControllerDto {

    public Long size;

    public SessionTypeEnumEnum sessionType;

    public ZonedDateTime createdTime;

    public Long page;

    public Long sessionId;

    public String type;

    public Long getSize() {
        return size;
    } 

    public void setSize(Long size) {
        this.size = size; 
    } 

    public SessionTypeEnumEnum getSessionType() {
        return sessionType;
    } 

    public void setSessionType(SessionTypeEnumEnum sessionType) {
        this.sessionType = sessionType; 
    } 

    public ZonedDateTime getCreatedTime() {
        return createdTime;
    } 

    public void setCreatedTime(ZonedDateTime createdTime) {
        this.createdTime = createdTime; 
    } 

    public Long getPage() {
        return page;
    } 

    public void setPage(Long page) {
        this.page = page; 
    } 

    public Long getSessionId() {
        return sessionId;
    } 

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId; 
    } 

    public String getType() {
        return type;
    } 

    public void setType(String type) {
        this.type = type; 
    } 

}
