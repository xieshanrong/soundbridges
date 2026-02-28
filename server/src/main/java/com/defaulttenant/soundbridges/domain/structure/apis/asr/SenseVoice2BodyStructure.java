package com.defaulttenant.soundbridges.domain.structure.apis.asr; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class SenseVoice2BodyStructure {

    public List<AsrDataStructure> data = new ArrayList<>();

    public List<AsrDataStructure> getData() {
        return data;
    } 

    public void setData(List<AsrDataStructure> data) {
        this.data = data; 
    } 

}
