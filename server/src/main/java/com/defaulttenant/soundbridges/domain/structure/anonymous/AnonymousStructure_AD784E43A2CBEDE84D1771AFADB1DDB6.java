package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundGeneralModelEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6 {

    public SoundGeneralModelEntity soundGeneralModel;

    public SoundGeneralModelEntity getSoundGeneralModel() {
        return soundGeneralModel;
    } 

    public void setSoundGeneralModel(SoundGeneralModelEntity soundGeneralModel) {
        this.soundGeneralModel = soundGeneralModel; 
    } 

}
