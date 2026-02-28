package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1 {

    public ReportResultsMainEntity reportResultsMain;

    public ReportResultsMainEntity getReportResultsMain() {
        return reportResultsMain;
    } 

    public void setReportResultsMain(ReportResultsMainEntity reportResultsMain) {
        this.reportResultsMain = reportResultsMain; 
    } 

}
