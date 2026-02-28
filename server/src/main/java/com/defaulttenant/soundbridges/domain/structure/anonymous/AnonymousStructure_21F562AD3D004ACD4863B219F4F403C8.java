package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundActivityEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskConfigEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8 {

    public SoundTaskConfigEntity soundTaskConfig;

    public SoundActivityEntity soundActivity;

    public SoundTaskConfigEntity getSoundTaskConfig() {
        return soundTaskConfig;
    } 

    public void setSoundTaskConfig(SoundTaskConfigEntity soundTaskConfig) {
        this.soundTaskConfig = soundTaskConfig; 
    } 

    public SoundActivityEntity getSoundActivity() {
        return soundActivity;
    } 

    public void setSoundActivity(SoundActivityEntity soundActivity) {
        this.soundActivity = soundActivity; 
    } 

}
