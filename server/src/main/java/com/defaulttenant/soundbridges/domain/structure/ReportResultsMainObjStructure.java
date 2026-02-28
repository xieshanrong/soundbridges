package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainDimensionsEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainWorstCasesEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ReportResultsMainObjStructure {

    @Label("主表数据")
    public ReportResultsMainEntity reportResultsMain;

    @Label("维度数据")
    public List<ReportResultsMainDimensionsEntity> reportResultsMainDimensionsList = new ArrayList<>();

    @Label("最差列表")
    public List<ReportResultsMainWorstCasesEntity> reportResultsMainWorstCasesList = new ArrayList<>();

    @Label("编码")
    public String code;

    @Label("消息")
    public String msg;

    public ReportResultsMainEntity getReportResultsMain() {
        return reportResultsMain;
    } 

    public void setReportResultsMain(ReportResultsMainEntity reportResultsMain) {
        this.reportResultsMain = reportResultsMain; 
    } 

    public List<ReportResultsMainDimensionsEntity> getReportResultsMainDimensionsList() {
        return reportResultsMainDimensionsList;
    } 

    public void setReportResultsMainDimensionsList(List<ReportResultsMainDimensionsEntity> reportResultsMainDimensionsList) {
        this.reportResultsMainDimensionsList = reportResultsMainDimensionsList; 
    } 

    public List<ReportResultsMainWorstCasesEntity> getReportResultsMainWorstCasesList() {
        return reportResultsMainWorstCasesList;
    } 

    public void setReportResultsMainWorstCasesList(List<ReportResultsMainWorstCasesEntity> reportResultsMainWorstCasesList) {
        this.reportResultsMainWorstCasesList = reportResultsMainWorstCasesList; 
    } 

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

}
