package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ReportResultsMainListStructure {

    public String code;

    public String msg;

    public List<ReportResultsMainEntity> reportResultsMainList = new ArrayList<>();

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

    public String getMsg() {
        return msg;
    } 

    public void setMsg(String msg) {
        this.msg = msg; 
    } 

    public List<ReportResultsMainEntity> getReportResultsMainList() {
        return reportResultsMainList;
    } 

    public void setReportResultsMainList(List<ReportResultsMainEntity> reportResultsMainList) {
        this.reportResultsMainList = reportResultsMainList; 
    } 

}
