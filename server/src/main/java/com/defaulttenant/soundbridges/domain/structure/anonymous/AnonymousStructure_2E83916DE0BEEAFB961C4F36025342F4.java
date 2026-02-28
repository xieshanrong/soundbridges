package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundUserSubtaskEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4 {

    public SoundUserSubtaskEntity soundUserSubtask;

    public SoundUserSubtaskEntity getSoundUserSubtask() {
        return soundUserSubtask;
    } 

    public void setSoundUserSubtask(SoundUserSubtaskEntity soundUserSubtask) {
        this.soundUserSubtask = soundUserSubtask; 
    } 

}
