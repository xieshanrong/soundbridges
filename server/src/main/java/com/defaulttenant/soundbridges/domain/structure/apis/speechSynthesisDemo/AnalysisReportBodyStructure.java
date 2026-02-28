package com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnalysisReportBodyStructure {

    public List<Report_dataStructure> data = new ArrayList<>();

    public Long top_n;

    public List<Report_dataStructure> getData() {
        return data;
    } 

    public void setData(List<Report_dataStructure> data) {
        this.data = data; 
    } 

    public Long getTop_n() {
        return top_n;
    } 

    public void setTop_n(Long top_n) {
        this.top_n = top_n; 
    } 

}
