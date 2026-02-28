package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.netease.lowcode.extensions.model.ParseRequest; 

public class EasyExcelParseBigDataExcelControllerDto {

    public ParseRequest request;

    public String handle;

    public ParseRequest getRequest() {
        return request;
    } 

    public void setRequest(ParseRequest request) {
        this.request = request; 
    } 

    public String getHandle() {
        return handle;
    } 

    public void setHandle(String handle) {
        this.handle = handle; 
    } 

}
