package com.defaulttenant.soundbridges.domain.structure.apis.AudioEvaluation; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class VoiceassessmentBodyStructure {

    public List<Assessment_req_detailsStructure> data = new ArrayList<>();

    public List<Assessment_req_detailsStructure> getData() {
        return data;
    } 

    public void setData(List<Assessment_req_detailsStructure> data) {
        this.data = data; 
    } 

}
