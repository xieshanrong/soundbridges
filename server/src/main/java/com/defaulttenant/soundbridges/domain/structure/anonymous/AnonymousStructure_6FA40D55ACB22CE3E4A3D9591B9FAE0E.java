package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainDimensionsEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E {

    public ReportResultsMainDimensionsEntity reportResultsMainDimensions;

    public ReportResultsMainDimensionsEntity getReportResultsMainDimensions() {
        return reportResultsMainDimensions;
    } 

    public void setReportResultsMainDimensions(ReportResultsMainDimensionsEntity reportResultsMainDimensions) {
        this.reportResultsMainDimensions = reportResultsMainDimensions; 
    } 

}
