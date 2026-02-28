package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundBridgesLoginlogEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E {

    public SoundBridgesLoginlogEntity soundBridgesLoginlog;

    public SoundBridgesLoginlogEntity getSoundBridgesLoginlog() {
        return soundBridgesLoginlog;
    } 

    public void setSoundBridgesLoginlog(SoundBridgesLoginlogEntity soundBridgesLoginlog) {
        this.soundBridgesLoginlog = soundBridgesLoginlog; 
    } 

}
