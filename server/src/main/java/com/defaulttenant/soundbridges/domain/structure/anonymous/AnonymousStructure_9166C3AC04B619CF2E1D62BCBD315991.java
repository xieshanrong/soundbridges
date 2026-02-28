package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundTaskDetailConfigEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991 {

    public SoundTaskDetailConfigEntity soundTaskDetailConfig;

    public SoundTaskDetailConfigEntity getSoundTaskDetailConfig() {
        return soundTaskDetailConfig;
    } 

    public void setSoundTaskDetailConfig(SoundTaskDetailConfigEntity soundTaskDetailConfig) {
        this.soundTaskDetailConfig = soundTaskDetailConfig; 
    } 

}
