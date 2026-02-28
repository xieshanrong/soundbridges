package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_5C2769E57B56CD97D18193E2F437588D {

    public AnonymousStructure_841DDF0F0E5F1BED40FBB5285DC0AD7D reportResultsMain;

    public AnonymousStructure_841DDF0F0E5F1BED40FBB5285DC0AD7D getReportResultsMain() {
        return reportResultsMain;
    } 

    public void setReportResultsMain(AnonymousStructure_841DDF0F0E5F1BED40FBB5285DC0AD7D reportResultsMain) {
        this.reportResultsMain = reportResultsMain; 
    } 

}
