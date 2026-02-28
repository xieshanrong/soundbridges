package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5 {

    public SoundBridgesTempTokenEntity soundBridgesTempToken;

    public SoundBridgesTempTokenEntity getSoundBridgesTempToken() {
        return soundBridgesTempToken;
    } 

    public void setSoundBridgesTempToken(SoundBridgesTempTokenEntity soundBridgesTempToken) {
        this.soundBridgesTempToken = soundBridgesTempToken; 
    } 

}
