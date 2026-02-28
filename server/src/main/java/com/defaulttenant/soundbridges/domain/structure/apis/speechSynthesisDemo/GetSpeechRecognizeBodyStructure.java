package com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class GetSpeechRecognizeBodyStructure {

    public List<AsrRequestBodyDataStructure> data = new ArrayList<>();

    public List<AsrRequestBodyDataStructure> getData() {
        return data;
    } 

    public void setData(List<AsrRequestBodyDataStructure> data) {
        this.data = data; 
    } 

}
