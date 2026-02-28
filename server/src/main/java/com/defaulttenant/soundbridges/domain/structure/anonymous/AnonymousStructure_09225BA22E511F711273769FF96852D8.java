package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundTaskConfigEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_09225BA22E511F711273769FF96852D8 {

    public SoundTaskConfigEntity soundTaskConfig;

    public SoundTaskConfigEntity getSoundTaskConfig() {
        return soundTaskConfig;
    } 

    public void setSoundTaskConfig(SoundTaskConfigEntity soundTaskConfig) {
        this.soundTaskConfig = soundTaskConfig; 
    } 

}
