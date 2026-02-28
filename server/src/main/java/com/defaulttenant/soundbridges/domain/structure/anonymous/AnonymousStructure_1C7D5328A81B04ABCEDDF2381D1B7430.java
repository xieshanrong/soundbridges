package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_1C7D5328A81B04ABCEDDF2381D1B7430 {

    public AnonymousStructure_99F30D8C7176DAE95894A4AC499E93A2 soundTrainingData;

    public AnonymousStructure_99F30D8C7176DAE95894A4AC499E93A2 getSoundTrainingData() {
        return soundTrainingData;
    } 

    public void setSoundTrainingData(AnonymousStructure_99F30D8C7176DAE95894A4AC499E93A2 soundTrainingData) {
        this.soundTrainingData = soundTrainingData; 
    } 

}
