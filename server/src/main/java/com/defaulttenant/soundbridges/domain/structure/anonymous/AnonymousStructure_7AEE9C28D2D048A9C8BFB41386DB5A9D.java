package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundTaskConfigEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskDetailConfigEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D {

    public SoundTaskDetailConfigEntity soundTaskDetailConfig;

    public SoundTaskConfigEntity soundTaskConfig;

    public SoundTaskDetailConfigEntity getSoundTaskDetailConfig() {
        return soundTaskDetailConfig;
    } 

    public void setSoundTaskDetailConfig(SoundTaskDetailConfigEntity soundTaskDetailConfig) {
        this.soundTaskDetailConfig = soundTaskDetailConfig; 
    } 

    public SoundTaskConfigEntity getSoundTaskConfig() {
        return soundTaskConfig;
    } 

    public void setSoundTaskConfig(SoundTaskConfigEntity soundTaskConfig) {
        this.soundTaskConfig = soundTaskConfig; 
    } 

}
