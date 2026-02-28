package com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfVoiceassessmentStructure {

    public String status = "";

    public List<ReviewResultsDetailsStructure> results = new ArrayList<>();

    public String getStatus() {
        return status;
    } 

    public void setStatus(String status) {
        this.status = status; 
    } 

    public List<ReviewResultsDetailsStructure> getResults() {
        return results;
    } 

    public void setResults(List<ReviewResultsDetailsStructure> results) {
        this.results = results; 
    } 

}
