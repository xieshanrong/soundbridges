package com.defaulttenant.soundbridges.domain.structure.apis.AudioEvaluation; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfVoiceassessmentStructure {

    public String status;

    public List<Assessment_resp_reviewResultsStructure> results = new ArrayList<>();

    public String getStatus() {
        return status;
    } 

    public void setStatus(String status) {
        this.status = status; 
    } 

    public List<Assessment_resp_reviewResultsStructure> getResults() {
        return results;
    } 

    public void setResults(List<Assessment_resp_reviewResultsStructure> results) {
        this.results = results; 
    } 

}
