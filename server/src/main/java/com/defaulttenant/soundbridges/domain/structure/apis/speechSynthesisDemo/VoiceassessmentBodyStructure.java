package com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class VoiceassessmentBodyStructure {

    public List<VoiceAssessmentDataStructure> data = new ArrayList<>();

    public List<VoiceAssessmentDataStructure> getData() {
        return data;
    } 

    public void setData(List<VoiceAssessmentDataStructure> data) {
        this.data = data; 
    } 

}
