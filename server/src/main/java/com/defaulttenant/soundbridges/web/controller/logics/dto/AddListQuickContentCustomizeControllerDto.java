package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import java.util.List; 

public class AddListQuickContentCustomizeControllerDto {

    public String groupparam;

    public List<String> QuickContentList;

    public String getGroupparam() {
        return groupparam;
    } 

    public void setGroupparam(String groupparam) {
        this.groupparam = groupparam; 
    } 

    public List<String> getQuickContentList() {
        return QuickContentList;
    } 

    public void setQuickContentList(List<String> QuickContentList) {
        this.QuickContentList = QuickContentList; 
    } 

}
