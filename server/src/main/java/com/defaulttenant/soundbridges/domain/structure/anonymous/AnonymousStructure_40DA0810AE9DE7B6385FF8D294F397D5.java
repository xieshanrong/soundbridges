package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainWorstCasesEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5 {

    public ReportResultsMainWorstCasesEntity reportResultsMainWorstCases;

    public ReportResultsMainWorstCasesEntity getReportResultsMainWorstCases() {
        return reportResultsMainWorstCases;
    } 

    public void setReportResultsMainWorstCases(ReportResultsMainWorstCasesEntity reportResultsMainWorstCases) {
        this.reportResultsMainWorstCases = reportResultsMainWorstCases; 
    } 

}
