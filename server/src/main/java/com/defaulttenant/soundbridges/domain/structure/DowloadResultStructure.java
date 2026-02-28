package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class DowloadResultStructure {

    public DowloadParamStructure result;

    public DowloadParamStructure getResult() {
        return result;
    } 

    public void setResult(DowloadParamStructure result) {
        this.result = result; 
    } 

}
