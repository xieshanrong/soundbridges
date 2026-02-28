package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundActivityEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32 {

    public SoundActivityEntity soundActivity;

    public SoundActivityEntity getSoundActivity() {
        return soundActivity;
    } 

    public void setSoundActivity(SoundActivityEntity soundActivity) {
        this.soundActivity = soundActivity; 
    } 

}
