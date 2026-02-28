package com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class Report_dataStructure {

    public String status;

    public List<Report_resultsStructure> results = new ArrayList<>();

    public String getStatus() {
        return status;
    } 

    public void setStatus(String status) {
        this.status = status; 
    } 

    public List<Report_resultsStructure> getResults() {
        return results;
    } 

    public void setResults(List<Report_resultsStructure> results) {
        this.results = results; 
    } 

}
