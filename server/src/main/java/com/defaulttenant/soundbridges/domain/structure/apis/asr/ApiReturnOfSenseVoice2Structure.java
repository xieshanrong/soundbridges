package com.defaulttenant.soundbridges.domain.structure.apis.asr; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfSenseVoice2Structure {

    public List<AsrResultStructure> results = new ArrayList<>();

    public String status = "";

    public List<AsrResultStructure> getResults() {
        return results;
    } 

    public void setResults(List<AsrResultStructure> results) {
        this.results = results; 
    } 

    public String getStatus() {
        return status;
    } 

    public void setStatus(String status) {
        this.status = status; 
    } 

}
