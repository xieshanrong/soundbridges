package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundTrainingDataEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085 {

    public SoundTrainingDataEntity soundTrainingData;

    public SoundTrainingDataEntity getSoundTrainingData() {
        return soundTrainingData;
    } 

    public void setSoundTrainingData(SoundTrainingDataEntity soundTrainingData) {
        this.soundTrainingData = soundTrainingData; 
    } 

}
