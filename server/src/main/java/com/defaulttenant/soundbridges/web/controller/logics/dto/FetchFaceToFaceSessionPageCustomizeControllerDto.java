package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.SessionTypeEnumEnum; 

public class FetchFaceToFaceSessionPageCustomizeControllerDto {

    public Long size;

    public SessionTypeEnumEnum sessionType;

    public Long page;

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

    public Long getPage() {
        return page;
    } 

    public void setPage(Long page) {
        this.page = page; 
    } 

}
